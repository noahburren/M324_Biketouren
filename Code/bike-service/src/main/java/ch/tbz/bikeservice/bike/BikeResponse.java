package ch.tbz.bikeservice.bike;

import java.math.BigDecimal;
import java.time.Instant;

/** Antwort mit dem gespeicherten Bike. US2 ({@code GET /bikes}) kann dasselbe Format verwenden. */
public record BikeResponse(Long id, String type, String frameNumber, BigDecimal wheelSize, Instant createdAt) {

    static BikeResponse from(Bike bike) {
        return new BikeResponse(bike.getId(), bike.getType(), bike.getFrameNumber(),
                bike.getWheelSize(), bike.getCreatedAt());
    }
}
