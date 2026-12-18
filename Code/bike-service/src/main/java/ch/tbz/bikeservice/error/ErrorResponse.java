package ch.tbz.bikeservice.error;

import java.util.List;

/**
 * US1.4 · Einheitliches Fehlerformat des Bike-Service.
 *
 * <pre>
 * {
 *   "status": 400,
 *   "error": "Bad Request",
 *   "message": "Validierung fehlgeschlagen",
 *   "fieldErrors": [ { "field": "wheelSize", "reason": "muss grösser als 0 sein" } ]
 * }
 * </pre>
 */
public record ErrorResponse(int status, String error, String message, List<FieldErrorDetail> fieldErrors) {

    public record FieldErrorDetail(String field, String reason) {
    }
}
