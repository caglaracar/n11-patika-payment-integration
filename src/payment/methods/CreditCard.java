package payment.methods;

import payment.PaymentException;
import payment.PaymentMethod;

public class CreditCard implements PaymentMethod {

    private final String cardNumber;
    private final String cardHolder;

    public CreditCard(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public String getName() {
        return "Kredi Kartı";
    }

    @Override
    public void pay(double amount) {
        if (cardNumber == null || cardNumber.length() < 16) {
            throw new PaymentException("Geçersiz kart numarası.");
        }
        System.out.println(cardHolder + " adına " + amount + " TL kredi kartıyla ödendi.");
    }
}
