package ch.tbz.bikeservice.bike;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

/**
 * US1.1 · Bike-Datenmodell. Das Schema dazu steht in
 * {@code src/main/resources/db/migration/V1__create_bike.sql}.
 */
@Entity
@Table(name = "bike")
public class Bike {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bike_type", nullable = false, length = 100)
    private String type;

    @Column(name = "frame_number", nullable = false, unique = true, length = 100)
    private String frameNumber;

    @Column(name = "wheel_size", nullable = false, precision = 5, scale = 2)
    private BigDecimal wheelSize;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected Bike() {
        // für JPA
    }

    public Bike(String type, String frameNumber, BigDecimal wheelSize) {
        this.type = type;
        this.frameNumber = frameNumber;
        this.wheelSize = wheelSize;
    }

    /** ID kommt von der Datenbank, das Erstellungsdatum setzt der Server beim Speichern. */
    @PrePersist
    void onCreate() {
        // PostgreSQL speichert Mikrosekunden, darum hier gleich darauf kürzen.
        createdAt = Instant.now().truncatedTo(ChronoUnit.MICROS);
    }

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getFrameNumber() {
        return frameNumber;
    }

    public BigDecimal getWheelSize() {
        return wheelSize;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
