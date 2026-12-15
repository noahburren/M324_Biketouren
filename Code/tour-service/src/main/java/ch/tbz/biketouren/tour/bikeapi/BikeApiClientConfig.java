package ch.tbz.biketouren.tour.bikeapi;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@EnableConfigurationProperties(BikeApiProperties.class)
public class BikeApiClientConfig {

    @Bean
    RestClient bikeApiRestClient(BikeApiProperties properties) {
        return RestClient.builder()
                .baseUrl(properties.url().toString())
                .build();
    }
}
