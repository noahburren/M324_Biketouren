package ch.tbz.bikeservice.bike;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BikeRepository extends JpaRepository<Bike, Long> {

    boolean existsByFrameNumber(String frameNumber);
}
