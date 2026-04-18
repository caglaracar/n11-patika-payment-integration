import payment.PaymentService;
import payment.methods.ApplePay;
import payment.methods.CreditCard;
import payment.methods.PayPal;

public class Main {

    public static void main(String[] args) {
        PaymentService service = new PaymentService();

        // 200 status code durumlarım
        service.checkout(new CreditCard("1234567812345678", "Çağlar Acar"), 250.0);
        service.checkout(new PayPal("caglar@example.com"), 99.90);
        service.checkout(new ApplePay("iphone-15"), 499.0);

        System.out.println("******-----------------------******");

        // Hatalı durum örnekleri (400 status code gibi)
        service.checkout(new PayPal("invalid-mail-example"), 50.0);
        service.checkout(new CreditCard("1234", "Ahmet"), 100.0);
        service.checkout(new ApplePay("iphone-15"), -20.0);
    }
}