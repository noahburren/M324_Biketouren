package ch.tbz.bikeservice.bike;

/** Ein Bike mit dieser Rahmennummer existiert bereits (führt zu HTTP 409). */
public class DuplicateFrameNumberException extends RuntimeException {

    public DuplicateFrameNumberException(String frameNumber) {
        super("Rahmennummer '" + frameNumber + "' existiert bereits");
    }
}
