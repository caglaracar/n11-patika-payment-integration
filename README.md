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
  `PayPal` sadece PayPal ödemesini yapıyor. `PaymentService` ise sadece
  akışı yönetiyor.
- **OCP**: Apple Pay eklenirken `PaymentService` ve diğer yöntemler
  değişmedi, sadece yeni bir sınıf eklendi.
- **LSP**: `PaymentService` hangi yöntem gelirse gelsin aynı şekilde
  çalışıyor, tüm yöntemler birbirinin yerine geçebiliyor.
- **DIP**: `PaymentService` somut sınıflara değil `PaymentMethod`
  arayüzüne bağımlı.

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
