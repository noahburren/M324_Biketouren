package ch.tbz.bikeservice.bike;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

/**
 * Dieselben {@code GET /bikes}-Tests gegen ein echtes PostgreSQL 17 im Container.
 * Maven Failsafe führt die Klasse in "mvn verify" aus. Ohne laufendes Docker wird sie übersprungen.
 */
@SpringBootTest
@Testcontainers(disabledWithoutDocker = true)
class BikeListPostgresIT extends AbstractBikeListTest {

    @Container
    static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    @DynamicPropertySource
    static void datasource(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
    }
}
