package ch.tbz.biketouren.tour.bikeapi;

import java.net.URI;

import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties("bike-api")
public record BikeApiProperties(@NotNull URI url) {
}
