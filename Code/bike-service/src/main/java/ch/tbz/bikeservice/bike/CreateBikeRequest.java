package ch.tbz.bikeservice.bike;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * US1.2 · Request-Body für {@code POST /bikes}. ID und Erstellungsdatum fehlen bewusst,
 * sie werden serverseitig erzeugt. Die Grenzen passen zu den Spalten in V1__create_bike.sql.
 */
public record CreateBikeRequest(

        @NotBlank(message = "darf nicht leer sein")
        @Size(max = 100, message = "darf höchstens 100 Zeichen lang sein")
        String type,

        @NotBlank(message = "darf nicht leer sein")
        @Size(max = 100, message = "darf höchstens 100 Zeichen lang sein")
        String frameNumber,

        @NotNull(message = "darf nicht leer sein")
        @Positive(message = "muss grösser als 0 sein")
        @Digits(integer = 3, fraction = 2, message = "darf höchstens 3 Vor- und 2 Nachkommastellen haben")
        BigDecimal wheelSize) {
}
