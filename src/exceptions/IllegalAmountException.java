package exceptions;

public class IllegalAmountException extends AccountException {
    public IllegalAmountException(String message) {
        super(message);
    }
}
