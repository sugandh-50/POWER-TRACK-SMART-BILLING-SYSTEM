package powertrack.exception;

/**
 * Thrown when recorded demand exceeds sanctioned load.
 */
public class LoadExceededException extends PowerTrackException {
    public LoadExceededException(String message) {
        super(message);
    }
}
