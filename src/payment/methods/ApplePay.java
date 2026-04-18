package payment.methods;

import payment.PaymentException;
import payment.PaymentMethod;

// Yeni eklenen ödeme yöntemi.
// Mevcut hiçbir sınıfa dokunmadan sadece PaymentMethod arayüzünü uyguladık (OCP).
public class ApplePay implements PaymentMethod {

    private final String deviceId;

    public ApplePay(String deviceId) {
        this.deviceId = deviceId;
    }

    @Override
    public String getName() {
        return "Apple Pay";
    }

    @Override
    public void pay(double amount) {
        if (deviceId == null || deviceId.isEmpty()) {
            throw new PaymentException("Apple Pay cihazı tanınmadı.");
        }
        System.out.println(deviceId + " cihazıyla " + amount + " TL Apple Pay ile ödendi.");
    }
}
