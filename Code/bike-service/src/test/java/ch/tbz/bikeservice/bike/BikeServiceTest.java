package ch.tbz.bikeservice.bike;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.data.domain.Sort;

/** US2.2 · Unit-Tests für {@link BikeService#findAll()}. Das Repository ist ein Mock, keine Datenbank. */
class BikeServiceTest {

    private final BikeRepository repository = mock(BikeRepository.class);
    private final BikeService service = new BikeService(repository);

    @Test
    void findAllFragtNachIdAufsteigendSortiertAb() {
        when(repository.findAll(any(Sort.class))).thenReturn(List.of());

        service.findAll();

        verify(repository).findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    @Test
    void findAllGibtDieBikesDesRepositoriesUnveraendertZurueck() {
        Bike a = mock(Bike.class);
        Bike b = mock(Bike.class);
        when(repository.findAll(any(Sort.class))).thenReturn(List.of(a, b));

        assertThat(service.findAll()).containsExactly(a, b);
    }

    @Test
    void findAllGibtLeereListeStattNullZurueck() {
        when(repository.findAll(any(Sort.class))).thenReturn(List.of());

        assertThat(service.findAll()).isNotNull().isEmpty();
    }

    @Test
    void datenbankfehlerWirdNichtVerschluckt() {
        when(repository.findAll(any(Sort.class)))
                .thenThrow(new DataAccessResourceFailureException("DB down"));

        // Der Fehler muss bis zum GlobalExceptionHandler durchkommen, damit dort 500 entsteht.
        assertThatThrownBy(service::findAll).isInstanceOf(DataAccessResourceFailureException.class);
    }
}
