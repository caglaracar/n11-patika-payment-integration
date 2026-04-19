# Ödeme Yöntemi Entegrasyonu

Patika ödevi: Mevcut bir ödeme ekranına SOLID prensiplerine uygun şekilde
yeni bir ödeme yöntemi eklemek.

Projede başlangıçta **Kredi Kartı** ve **PayPal** yöntemleri vardı.
Yeni yöntem olarak **Apple Pay** eklendi.

## Çalıştırma

```bash
javac -d out $(find src -name "*.java")
java  -cp out Main
```

Ya da IntelliJ'de `Main` sınıfını çalıştırabilirsiniz.

## Proje Yapısı

```
src/
├── Main.java                     // örnek kullanım
└── payment/
    ├── PaymentMethod.java        // ortak arayüz
    ├── PaymentService.java       // ödeme akışını yürüten sınıf
    ├── PaymentException.java
    ├── PaymentMethodFactory.java // reflection ile yöntem üretimi
    ├── validation/               // Chain of Responsibility
    │   ├── PaymentValidator.java
    │   ├── MethodValidator.java
    │   └── AmountValidator.java
    └── methods/
        ├── CreditCard.java
        ├── PayPal.java
        └── ApplePay.java         // yeni eklenen yöntem
```

## Yaklaşım

Tüm ödeme yöntemleri `PaymentMethod` arayüzünü uygular.
`PaymentService` bu arayüze bağımlıdır, somut sınıfları bilmez.
Yeni bir yöntem eklemek için sadece yeni bir sınıf yazıp arayüzü implement
etmek yeterli — mevcut sınıflara dokunmaya gerek yok.

### SOLID karşılıkları

- **SRP**: Her sınıfın tek işi var. `CreditCard` sadece kart ödemesini,
  `PayPal` sadece PayPal ödemesini yapıyor. `PaymentService` sadece akışı
  yönetiyor, doğrulama kuralları ayrı `validation` paketinde.
- **OCP**: Yeni ödeme yöntemi ya da yeni doğrulama kuralı eklerken mevcut
  sınıflara dokunmuyoruz; sadece yeni sınıf yazıp ekliyoruz.
- **LSP**: `PaymentService` hangi yöntem gelirse gelsin aynı şekilde
  çalışıyor, tüm yöntemler birbirinin yerine geçebiliyor.
- **ISP**: `PaymentMethod` arayüzü sadece iki metot içeriyor; sınıflar
  kullanmadıkları davranışlara zorlanmıyor.
- **DIP**: `PaymentService` somut sınıflara değil `PaymentMethod` ve
  `PaymentValidator` soyutlamalarına bağlı. `PaymentMethodFactory` ile
  somut sınıf adları derleme zamanında değil çalışma zamanında çözülüyor.

### Chain of Responsibility (Doğrulama Zinciri)

Doğrulama kuralları artık `PaymentService`'in içinde gömülü değil;
`payment.validation` paketinde küçük halkalar halinde:

```
MethodValidator  →  AmountValidator  →  (sonraki kurallar...)
```

Her halka kendi kontrolünü yapar ve sıradakine devreder. Yeni bir kural
eklemek için (örn. `MaxAmountValidator`) sadece `PaymentValidator`'dan
türeyen yeni bir sınıf yazıp zincire `linkWith` ile bağlamak yeterli.
`PaymentService` bu kurallardan habersizdir.

### Reflection (PaymentMethodFactory)

`PaymentMethodFactory.create("CreditCard", "1234...", "Ad Soyad")` çağrısı
`payment.methods.CreditCard` sınıfını çalışma zamanında bulur, parametre
sayısına uyan constructor'ı bulup nesneyi oluşturur. Böylece ileride
ödeme yöntemleri bir konfigürasyon dosyasından / kullanıcı seçiminden
string olarak gelse bile `Main`'i değiştirmeye gerek kalmaz.

## Yeni bir ödeme yöntemi nasıl eklenir?

Örnek: Google Pay eklemek için `payment/methods/GooglePay.java` yazıp
`PaymentMethod` arayüzünü implement etmek yeterli:

```java
public class GooglePay implements PaymentMethod {
    @Override public String getName() { return "Google Pay"; }
    @Override public boolean pay(double amount) { /* ... */ return true; }
}
```

Ardından `Main` içinde kullanılabilir:

```java
service.checkout(new GooglePay(), 150.0);
```

Mevcut hiçbir sınıf değişmez.
