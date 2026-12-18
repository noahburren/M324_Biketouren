package ch.tbz.bikeservice.bike;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/** Läuft mit "mvn test" ohne Docker: Profil "setup" verwendet die In-Memory-H2. */
@SpringBootTest
@ActiveProfiles("setup")
class BikeApiTests extends AbstractBikeApiTest {
}
