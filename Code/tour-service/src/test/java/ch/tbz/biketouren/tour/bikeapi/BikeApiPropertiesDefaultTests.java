package ch.tbz.biketouren.tour.bikeapi;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("setup")
class BikeApiPropertiesDefaultTests {

    @Autowired
    BikeApiProperties properties;

    @Test
    void ohneVariableGiltLocalhost() {
        assertThat(properties.url()).hasToString("http://localhost:8081");
    }
}
