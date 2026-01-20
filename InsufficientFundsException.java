
package activity9.exception;

public class InsufficientFundsException extends Exception {
    private final double currentBalance;

    public InsufficientFundsException(double currentBalance) {
        this.currentBalance = currentBalance;
    }

    @Override
    public String getMessage() {
        return String.format("%.2f", currentBalance);
    }
}
