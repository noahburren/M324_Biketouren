package ch.tbz.bikeservice.bike;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    /**
     * US2 · Liefert alle gespeicherten Bikes, sortiert nach ID (aufsteigend).
     * Ohne Sortierung wäre die Reihenfolge der Datenbank nicht garantiert.
     * Ist die Tabelle leer, kommt eine leere Liste zurück (kein Fehler).
     */
    @Transactional(readOnly = true)
    public List<Bike> findAll() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }
}
