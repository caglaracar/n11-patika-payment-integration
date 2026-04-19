package payment.validation;

import payment.methods.PaymentMethod;

// Chain of Responsibility deseni:
// Her validator kendi kontrolünü yapar, sonra zincirdeki bir sonrakine devreder.
// Yeni bir kural eklemek için yeni bir sınıf yazıp zincire bağlamak yeterli (OCP).
public abstract class PaymentValidator {

    private PaymentValidator next;

    // Zincire bir sonraki halkayı bağlar ve onu döner (kolay zincirleme için).
    public PaymentValidator linkWith(PaymentValidator next) {
        this.next = next;
        return next;
    }

    // Tüm zinciri çalıştırır.
    public void validate(PaymentMethod method, double amount) {
        check(method, amount);
        if (next != null) {
            next.validate(method, amount);
        }
    }

    // Her alt sınıf kendi kuralını burada uygular.
    protected abstract void check(PaymentMethod method, double amount);
}
