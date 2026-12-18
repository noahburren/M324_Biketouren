package ch.tbz.bikeservice.bike;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

/**
 * US2.2 · Tests für {@code GET /bikes} mit echter Datenbank (Controller → Service → Repository → DB).
 * Läuft gegen H2 ({@link BikeListTests}) und gegen PostgreSQL 17 ({@link BikeListPostgresIT}).
 */
abstract class AbstractBikeListTest {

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

    @Test
    void leereDatenbankGibt200MitLeeremArray() throws Exception {
        mvc.perform(get("/bikes"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("[]", JsonCompareMode.STRICT));
    }

    @Test
    void perPostErfasstesBikeErscheintInDerListe() throws Exception {
        mvc.perform(post("/bikes").contentType(MediaType.APPLICATION_JSON).content("""
                        {"type": "Mountainbike", "frameNumber": "WTU123", "wheelSize": 29}
                        """))
                .andExpect(status().isCreated());

        mvc.perform(get("/bikes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").isNumber())
                .andExpect(jsonPath("$[0].type").value("Mountainbike"))
                .andExpect(jsonPath("$[0].frameNumber").value("WTU123"))
                .andExpect(jsonPath("$[0].wheelSize").value(29))
                .andExpect(jsonPath("$[0].createdAt").isNotEmpty());
    }

    @Test
    void jedesBikeHatGenauDieFelderUndWerteAusDerDatenbank() throws Exception {
        insertBike("Rennrad", "RR-1", new BigDecimal("27.50"), Instant.parse("2026-12-18T09:30:00Z"));
        long id = repository.findAll().getFirst().getId();

        // STRICT: keine zusätzlichen oder fehlenden Felder, Werte exakt wie gespeichert.
        mvc.perform(get("/bikes"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        [{"id": %d, "type": "Rennrad", "frameNumber": "RR-1",
                          "wheelSize": 27.50, "createdAt": "2026-12-18T09:30:00Z"}]
                        """.formatted(id), JsonCompareMode.STRICT));
    }

    @Test
    void alleBikesWerdenAufsteigendNachIdGeliefert() throws Exception {
        // Rahmennummern absichtlich nicht alphabetisch, damit nur die ID die Reihenfolge bestimmt.
        insertBike("Citybike", "Z-3", new BigDecimal("28"), Instant.parse("2026-12-18T08:00:00Z"));
        insertBike("Mountainbike", "A-1", new BigDecimal("29"), Instant.parse("2026-12-18T07:00:00Z"));
        insertBike("Rennrad", "M-2", new BigDecimal("28"), Instant.parse("2026-12-18T09:00:00Z"));

        List<Long> idsInDb = repository.findAll().stream().map(Bike::getId).sorted().toList();

        mvc.perform(get("/bikes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].id").value(idsInDb.get(0)))
                .andExpect(jsonPath("$[1].id").value(idsInDb.get(1)))
                .andExpect(jsonPath("$[2].id").value(idsInDb.get(2)))
                .andExpect(jsonPath("$[0].frameNumber").value("Z-3"))
                .andExpect(jsonPath("$[1].frameNumber").value("A-1"))
                .andExpect(jsonPath("$[2].frameNumber").value("M-2"));
    }

    @Test
    void getAendertDieDatenbankNicht() throws Exception {
        insertBike("Citybike", "CB-1", new BigDecimal("28"), Instant.parse("2026-12-18T08:00:00Z"));

        mvc.perform(get("/bikes")).andExpect(status().isOk());
        mvc.perform(get("/bikes")).andExpect(status().isOk());

        assertThat(repository.count()).isEqualTo(1);
    }

    @Test
    void nichtUnterstuetzteMethodeGibt405UndNicht500() throws Exception {
        // Prüft, dass der neue 500er-Handler nur Datenbankfehler abfängt.
        mvc.perform(delete("/bikes")).andExpect(status().isMethodNotAllowed());
    }

    private void insertBike(String type, String frameNumber, BigDecimal wheelSize, Instant createdAt) {
        jdbc.update(INSERT_SQL, type, frameNumber, wheelSize, Timestamp.from(createdAt));
    }
}
