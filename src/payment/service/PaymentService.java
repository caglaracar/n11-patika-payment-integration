package payment.service;

import payment.exception.PaymentException;
import payment.methods.PaymentMethod;
import payment.validation.AmountValidator;
import payment.validation.MethodValidator;
import payment.validation.PaymentValidator;

// Ödeme akışını yöneten sınıf. Hangi yöntemin kullanıldığını bilmez,
// sadece PaymentMethod arayüzüne bağımlıdır (DIP).
// Doğrulama kuralları Chain of Responsibility ile ayrıştırıldı (SRP + OCP).
public class PaymentService {

    private final PaymentValidator validatorChain;

    public PaymentService() {
        // Varsayılan zincir: önce yöntem kontrolü, sonra tutar kontrolü.
        MethodValidator methodValidator = new MethodValidator();
        methodValidator.linkWith(new AmountValidator());
        this.validatorChain = methodValidator;
    }

    // Test veya özel kurallar için dışarıdan zincir verilebilsin.
    public PaymentService(PaymentValidator validatorChain) {
        this.validatorChain = validatorChain;
    }

    public void checkout(PaymentMethod method, double amount) {
        String methodName = (method != null) ? method.getName() : "Bilinmeyen";
        System.out.println("--- " + methodName + " ile ödeme başlatıldı ---");

        try {
            validatorChain.validate(method, amount);
            method.pay(amount);
            System.out.println("Ödeme başarılı.\n");
        } catch (PaymentException e) {
            System.out.println("Ödeme başarısız: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("Beklenmeyen hata: " + e.getMessage() + "\n");
        }
    }
}
