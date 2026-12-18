package ch.tbz.bikeservice.error;

import java.util.Comparator;
import java.util.List;

import ch.tbz.bikeservice.bike.DuplicateFrameNumberException;
import ch.tbz.bikeservice.error.ErrorResponse.FieldErrorDetail;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** US1.4 · Übersetzt Fehler in HTTP-Statuscodes und das Format {@link ErrorResponse}. */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Fehlendes Pflichtfeld, leerer Text oder Radhöhe ≤ 0 → 400 mit Feld und Grund. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException e) {
        List<FieldErrorDetail> fieldErrors = e.getBindingResult().getFieldErrors().stream()
                .map(error -> new FieldErrorDetail(error.getField(), error.getDefaultMessage()))
                .sorted(Comparator.comparing(FieldErrorDetail::field).thenComparing(FieldErrorDetail::reason))
                .toList();
        return build(HttpStatus.BAD_REQUEST, "Validierung fehlgeschlagen", fieldErrors);
    }

    /** Kein gültiges JSON oder falscher Datentyp (z.B. Text statt Zahl bei wheelSize) → 400. */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<ErrorResponse> handleUnreadable(HttpMessageNotReadableException e) {
        return build(HttpStatus.BAD_REQUEST,
                "Request-Body ist kein gültiges JSON oder enthält einen falschen Datentyp", List.of());
    }

    /** Rahmennummer existiert bereits → 409. */
    @ExceptionHandler(DuplicateFrameNumberException.class)
    ResponseEntity<ErrorResponse> handleDuplicate(DuplicateFrameNumberException e) {
        return build(HttpStatus.CONFLICT, e.getMessage(),
                List.of(new FieldErrorDetail("frameNumber", "existiert bereits")));
    }

    private static ResponseEntity<ErrorResponse> build(HttpStatus status, String message,
            List<FieldErrorDetail> fieldErrors) {
        ErrorResponse body = new ErrorResponse(status.value(), status.getReasonPhrase(), message, fieldErrors);
        return ResponseEntity.status(status).body(body);
    }
}
