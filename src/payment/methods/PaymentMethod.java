package payment.methods;

// Yeni bir yöntem eklemek için sadece bu arayüzü implement etmek yeterli olacaktırr!! (OCP yi burada uyguluyoruz).
public interface PaymentMethod {
    String getName();
    void pay(double amount);
}
