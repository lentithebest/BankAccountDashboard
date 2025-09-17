package bankingAppProject.exceptions;

@SuppressWarnings("serial")
public class MaximalWithdrawException extends RuntimeException {
    public MaximalWithdrawException(String message) {
        super(message);
    }
}