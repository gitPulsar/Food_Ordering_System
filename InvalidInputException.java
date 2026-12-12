/**
 * Thrown when user supplied data (phone, price, category, etc.) is invalid.
 * It is a checked exception so callers are forced to handle bad input.
 */
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}
