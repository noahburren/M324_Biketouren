package ch.tbz.biketouren.tour.bikeapi;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = "BIKE_API_URL=http://bike-service:8081")
@ActiveProfiles("setup")
class BikeApiPropertiesOverrideTests {

    @Autowired
    BikeApiProperties properties;

    @Test
    void variableUeberschreibtStandard() {
        assertThat(properties.url()).hasToString("http://bike-service:8081");
    }
}
