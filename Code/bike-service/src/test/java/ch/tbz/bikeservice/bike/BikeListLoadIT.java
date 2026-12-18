package ch.tbz.bikeservice.bike;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

/**
 * US2.3 · Lasttest: {@code GET /bikes} mit 10'000 Bikes in PostgreSQL 17.
 * Die gemessene Antwortzeit steht im Log ("Lasttest GET /bikes: …") und im Testnachweis.
 */
@SpringBootTest
@Testcontainers(disabledWithoutDocker = true)
class BikeListLoadIT {

    private static final Logger log = LoggerFactory.getLogger(BikeListLoadIT.class);

    static final int ANZAHL_BIKES = 10_000;
    /** Grosszügige Obergrenze, damit der Test auch auf langsamen Rechnern stabil bleibt. */
    static final Duration MAX_ANTWORTZEIT = Duration.ofSeconds(3);

    @Container
    static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    @DynamicPropertySource
    static void datasource(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
    }

    @Autowired
    WebApplicationContext context;

    @Autowired
    BikeRepository repository;

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void zehntausendBikesWerdenVollstaendigUndInnerhalbVon3SekundenGeliefert() throws Exception {
        MockMvc mvc = MockMvcBuilders.webAppContextSetup(context).build();
        repository.deleteAll();

        // Testdaten per Batch-Insert, damit das Befüllen nicht die Messung verfälscht.
        List<Object[]> rows = new ArrayList<>(ANZAHL_BIKES);
        Timestamp now = Timestamp.from(Instant.now());
        for (int i = 1; i <= ANZAHL_BIKES; i++) {
            rows.add(new Object[] {i % 2 == 0 ? "Rennrad" : "Mountainbike",
                    "LT-%05d".formatted(i), BigDecimal.valueOf(26 + i % 4), now});
        }
        jdbc.batchUpdate(
                "INSERT INTO bike (bike_type, frame_number, wheel_size, created_at) VALUES (?, ?, ?, ?)", rows);
        assertThat(repository.count()).isEqualTo(ANZAHL_BIKES);

        // Erster Aufruf zum Aufwärmen (Klassen laden, Verbindungen öffnen), gemessen wird der zweite.
        mvc.perform(get("/bikes")).andExpect(status().isOk());

        long start = System.nanoTime();
        mvc.perform(get("/bikes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(ANZAHL_BIKES));
        Duration antwortzeit = Duration.ofNanos(System.nanoTime() - start);

        log.info("Lasttest GET /bikes: {} Bikes in {} ms", ANZAHL_BIKES, antwortzeit.toMillis());
        assertThat(antwortzeit).isLessThan(MAX_ANTWORTZEIT);
    }
}
