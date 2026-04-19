package payment.exception;

// Ödeme sırasında oluşan hatalar için özel exception sınıfı tanımladık.
public class PaymentException extends RuntimeException {
    public PaymentException(String message) {
        super(message);
    }

    public PaymentException(String message, Throwable cause) {
        super(message, cause);
    }
}
