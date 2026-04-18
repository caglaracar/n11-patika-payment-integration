package payment;

// Ödeme akışını yöneten sınıf. Hangi yöntemin kullanıldığını bilmez,
// sadece PaymentMethod arayüzüne bağımlıdır (DIP).
public class PaymentService {

    public void checkout(PaymentMethod method, double amount) {
        System.out.println("--- " + method.getName() + " ile ödeme başlatıldı ---");

        try {
            if (amount <= 0) {
                throw new PaymentException("Tutar 0'dan büyük olmalı.");
            }
            method.pay(amount);
            System.out.println("Ödeme başarılı.\n");
        } catch (PaymentException e) {
            System.out.println("Ödeme başarısız: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("Beklenmeyen hata: " + e.getMessage() + "\n");
        }
    }
}
