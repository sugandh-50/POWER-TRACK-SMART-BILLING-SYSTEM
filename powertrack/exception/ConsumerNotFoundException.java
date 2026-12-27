package powertrack.exception;

/**
 * Thrown when service number does not exist in register or database.
 */
public class ConsumerNotFoundException extends PowerTrackException {
    public ConsumerNotFoundException(String message) {
        super(message);
    }
}
