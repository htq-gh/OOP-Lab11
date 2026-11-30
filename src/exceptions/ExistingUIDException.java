package exceptions;

public class ExistingUIDException extends AccountException {
    public ExistingUIDException(String message) {
        super(message);
    }
}
