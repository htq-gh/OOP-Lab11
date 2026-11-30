package exceptions;

public class ExistingUIDException extends RuntimeException {
    public ExistingUIDException(String message) {
        super(message);
    }
}
