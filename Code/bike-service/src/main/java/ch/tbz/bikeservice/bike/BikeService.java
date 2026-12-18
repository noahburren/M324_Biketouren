package ch.tbz.bikeservice.bike;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
public class BikeService {

    private final BikeRepository repository;

    public BikeService(BikeRepository repository) {
        this.repository = repository;
    }

    /**
     * Speichert ein gültiges Bike. Bei einer bereits vorhandenen Rahmennummer wird nichts
     * gespeichert und eine {@link DuplicateFrameNumberException} geworfen.
     */
    public Bike create(CreateBikeRequest request) {
        String type = request.type().trim();
        String frameNumber = request.frameNumber().trim();

        if (repository.existsByFrameNumber(frameNumber)) {
            throw new DuplicateFrameNumberException(frameNumber);
        }
        try {
            // saveAndFlush, damit ein Verstoss gegen UNIQUE sofort hier auffällt.
            return repository.saveAndFlush(new Bike(type, frameNumber, request.wheelSize()));
        } catch (DataIntegrityViolationException e) {
            // Zwei gleichzeitige Requests mit derselben Rahmennummer: die Prüfung oben
            // reicht dann nicht, der UNIQUE-Constraint der Datenbank verhindert den Eintrag.
            throw new DuplicateFrameNumberException(frameNumber);
        }
    }
}
