package ch.tbz.bikeservice.bike;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** US1.3 · Endpoint zum Erfassen eines Bikes. US2 · Endpoint zum Auslesen aller Bikes. */
@RestController
@RequestMapping("/bikes")
public class BikeController {

    private final BikeService service;

    public BikeController(BikeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BikeResponse create(@Valid @RequestBody CreateBikeRequest request) {
        return BikeResponse.from(service.create(request));
    }

    /**
     * US2 · {@code GET /bikes}: alle Bikes als JSON-Array, 200 OK.
     * Gleiches Format wie die Antwort von {@code POST /bikes} ({@link BikeResponse}).
     */
    @GetMapping
    public List<BikeResponse> getAll() {
        return service.findAll().stream()
                .map(BikeResponse::from)
                .toList();
    }
}
