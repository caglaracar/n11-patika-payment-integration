package payment.methods;

import payment.PaymentException;
import payment.PaymentMethod;

public class PayPal implements PaymentMethod {

    private final String email;

    public PayPal(String email) {
        this.email = email;
    }

    @Override
    public String getName() {
        return "PayPal";
    }

    @Override
    public void pay(double amount) {
        if (email == null || !email.contains("@")) {
            throw new PaymentException("Geçersiz PayPal hesabı.");
        }
        System.out.println(email + " hesabından " + amount + " TL PayPal ile ödendi.");
    }
}
