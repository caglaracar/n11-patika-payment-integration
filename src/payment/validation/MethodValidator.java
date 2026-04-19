package payment.validation;

import payment.exception.PaymentException;
import payment.methods.PaymentMethod;

// Zincirin ilk halkası: ödeme yöntemi var mı, adı düzgün mü?
public class MethodValidator extends PaymentValidator {

    @Override
    protected void check(PaymentMethod method, double amount) {
        if (method == null) {
            throw new PaymentException("Ödeme yöntemi seçilmedi.");
        }
        if (method.getName() == null || method.getName().isEmpty()) {
            throw new PaymentException("Ödeme yöntemi adı tanımsız.");
        }
    }
}
