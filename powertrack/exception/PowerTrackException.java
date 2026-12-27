package powertrack.exception;

/**
 * Common parent exception for all PowerTrack system domain errors.
 */
public class PowerTrackException extends Exception {
    public PowerTrackException(String message) {
        super(message);
    }

    public PowerTrackException(String message, Throwable cause) {
        super(message, cause);
    }
}
