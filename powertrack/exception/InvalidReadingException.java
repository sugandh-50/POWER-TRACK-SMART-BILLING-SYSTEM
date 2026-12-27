package powertrack.exception;

/**
 * Thrown when meter readers enter current readings lower than previous readings.
 */
public class InvalidReadingException extends PowerTrackException {
    public InvalidReadingException(String message) {
        super(message);
    }
}
