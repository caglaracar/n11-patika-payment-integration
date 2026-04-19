package payment.factory;

import payment.exception.PaymentException;
import payment.methods.PaymentMethod;

import java.lang.reflect.Constructor;

// Reflection ile ödeme yöntemi üretir.
// Böylece Main (ya da ileride bir config dosyası) somut sınıfın adını string
// olarak verebilir; PaymentService ve Main bu somut sınıflara derleme zamanında
// bağımlı olmak zorunda kalmaz (DIP'e ek bir katkı).
public class PaymentMethodFactory {

    private static final String METHODS_PACKAGE = "payment.methods.";

    public static PaymentMethod create(String simpleClassName, Object... args) {
        try {
            Class<?> clazz = Class.forName(METHODS_PACKAGE + simpleClassName);

            if (!PaymentMethod.class.isAssignableFrom(clazz)) {
                throw new PaymentException(simpleClassName + " bir PaymentMethod değil.");
            }

            for (Constructor<?> c : clazz.getDeclaredConstructors()) {
                if (c.getParameterCount() == args.length) {
                    return (PaymentMethod) c.newInstance(args);
                }
            }
            throw new PaymentException(
                    simpleClassName + " için uygun constructor bulunamadı.");
        } catch (PaymentException e) {
            throw e;
        } catch (ClassNotFoundException e) {
            throw new PaymentException(
                    "Ödeme yöntemi bulunamadı: " + simpleClassName, e);
        } catch (Exception e) {
            throw new PaymentException(
                    "Ödeme yöntemi oluşturulamadı: " + simpleClassName, e);
        }
    }
}
