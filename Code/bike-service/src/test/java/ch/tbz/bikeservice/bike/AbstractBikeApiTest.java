package ch.tbz.bikeservice.bike;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

/**
 * US1.5 · Tests für {@code POST /bikes}: Erfolg, alle Fehlerfälle und die DB-Constraints.
 * Läuft gegen H2 ({@link BikeApiTests}) und gegen PostgreSQL 17 ({@link BikeApiPostgresIT}).
 */
abstract class AbstractBikeApiTest {

    private static final String INSERT_SQL =
            "INSERT INTO bike (bike_type, frame_number, wheel_size, created_at) VALUES (?, ?, ?, ?)";

    @Autowired
    WebApplicationContext context;

    @Autowired
    BikeRepository repository;

    @Autowired
    JdbcTemplate jdbc;

    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
        repository.deleteAll();
    }

    // ---------- Erfolg ----------

    @Test
    void gueltigesBikeWirdMit201Gespeichert() throws Exception {
        postBike("""
                {"type": "Mountainbike", "frameNumber": "WTU123", "wheelSize": 29}
                """)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.type").value("Mountainbike"))
                .andExpect(jsonPath("$.frameNumber").value("WTU123"))
                .andExpect(jsonPath("$.wheelSize").value(29))
                .andExpect(jsonPath("$.createdAt").isNotEmpty());

        assertThat(repository.count()).isEqualTo(1);
    }

    @Test
    void idUndErstellungsdatumAusDemRequestWerdenIgnoriert() throws Exception {
        postBike("""
                {"id": 999, "createdAt": "2000-01-01T00:00:00Z",
                 "type": "Citybike", "frameNumber": "CB-1", "wheelSize": 28}
                """)
                .andExpect(status().isCreated());

        Bike saved = repository.findAll().getFirst();
        assertThat(saved.getId()).isNotEqualTo(999L);
        assertThat(saved.getCreatedAt()).isAfter(Instant.parse("2020-01-01T00:00:00Z"));
    }

    // ---------- 400 · fehlendes Pflichtfeld ----------

    @ParameterizedTest
    @ValueSource(strings = {"type", "frameNumber", "wheelSize"})
    void fehlendesPflichtfeldGibt400(String fehlendesFeld) throws Exception {
        Map<String, String> felder = new LinkedHashMap<>();
        felder.put("type", "\"Rennvelo\"");
        felder.put("frameNumber", "\"RV-7\"");
        felder.put("wheelSize", "28");
        felder.remove(fehlendesFeld);
        String json = felder.entrySet().stream()
                .map(feld -> "\"" + feld.getKey() + "\": " + feld.getValue())
                .collect(Collectors.joining(", ", "{", "}"));

        postBike(json)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.fieldErrors.length()").value(1))
                .andExpect(jsonPath("$.fieldErrors[0].field").value(fehlendesFeld))
                .andExpect(jsonPath("$.fieldErrors[0].reason").value("darf nicht leer sein"));

        assertThat(repository.count()).isZero();
    }

    @Test
    void leererTextGibt400() throws Exception {
        postBike("""
                {"type": "   ", "frameNumber": "RV-7", "wheelSize": 28}
                """)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors[0].field").value("type"));

        assertThat(repository.count()).isZero();
    }

    // ---------- 400 · Radhöhe ≤ 0 ----------

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-0.5"})
    void radhoeheKleinerGleichNullGibt400(String wheelSize) throws Exception {
        postBike("{\"type\": \"Rennvelo\", \"frameNumber\": \"RV-7\", \"wheelSize\": " + wheelSize + "}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.length()").value(1))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("wheelSize"));

        assertThat(repository.count()).isZero();
    }

    @Test
    void ungueltigesJsonGibt400() throws Exception {
        postBike("{\"type\": \"Rennvelo\", \"frameNumber\": \"RV-7\", \"wheelSize\": \"gross\"}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));

        assertThat(repository.count()).isZero();
    }

    // ---------- 409 · doppelte Rahmennummer ----------

    @Test
    void doppelteRahmennummerGibt409() throws Exception {
        postBike("""
                {"type": "Mountainbike", "frameNumber": "WTU123", "wheelSize": 29}
                """)
                .andExpect(status().isCreated());

        postBike("""
                {"type": "Citybike", "frameNumber": " WTU123 ", "wheelSize": 28}
                """)
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("frameNumber"))
                .andExpect(jsonPath("$.fieldErrors[0].reason").value("existiert bereits"));

        assertThat(repository.count()).isEqualTo(1);
        assertThat(repository.findAll().getFirst().getType()).isEqualTo("Mountainbike");
    }

    // ---------- DB-Constraints direkt (ohne API) ----------

    @Test
    void datenbankLehntFehlendePflichtfelderAb() {
        Timestamp now = Timestamp.from(Instant.now());
        assertThatThrownBy(() -> jdbc.update(INSERT_SQL, null, "F-1", 26, now))
                .isInstanceOf(DataIntegrityViolationException.class);
        assertThatThrownBy(() -> jdbc.update(INSERT_SQL, "Citybike", null, 26, now))
                .isInstanceOf(DataIntegrityViolationException.class);
        assertThatThrownBy(() -> jdbc.update(INSERT_SQL, "Citybike", "F-1", null, now))
                .isInstanceOf(DataIntegrityViolationException.class);
        assertThatThrownBy(() -> jdbc.update(INSERT_SQL, "Citybike", "F-1", 26, null))
                .isInstanceOf(DataIntegrityViolationException.class);
        assertThat(repository.count()).isZero();
    }

    @Test
    void datenbankLehntDoppelteRahmennummerAb() {
        Timestamp now = Timestamp.from(Instant.now());
        jdbc.update(INSERT_SQL, "Citybike", "F-1", 26, now);

        assertThatThrownBy(() -> jdbc.update(INSERT_SQL, "Rennvelo", "F-1", 28, now))
                .isInstanceOf(DataIntegrityViolationException.class);
        assertThat(repository.count()).isEqualTo(1);
    }

    @Test
    void datenbankLehntRadhoeheKleinerGleichNullAb() {
        Timestamp now = Timestamp.from(Instant.now());
        assertThatThrownBy(() -> jdbc.update(INSERT_SQL, "Citybike", "F-1", 0, now))
                .isInstanceOf(DataIntegrityViolationException.class);
        assertThat(repository.count()).isZero();
    }

    private ResultActions postBike(String json) throws Exception {
        return mvc.perform(post("/bikes").contentType(MediaType.APPLICATION_JSON).content(json));
    }
}
