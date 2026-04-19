package payment.validation;

import payment.exception.PaymentException;
import payment.methods.PaymentMethod;

// Zincirin ikinci halkası: tutar pozitif olmalı.
public class AmountValidator extends PaymentValidator {

    @Override
    protected void check(PaymentMethod method, double amount) {
        if (amount <= 0) {
            throw new PaymentException("Tutar 0'dan büyük olmalı.");
        }
    }
}
