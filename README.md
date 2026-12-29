# İKİNCİ HAT — Android başlangıç projesi

Bu ZIP, Samsung Galaxy A10s / Android 11 için hazırlanmış **başlangıç kaynak projesidir**.

## Şu an ne yapar?
- Android telefon durumu izni ister.
- Uygulama açıkken gelen GSM aramasının zil durumunu algılar.
- Ekranda gelen arama durumunu gösterir.

## Henüz ne yapmaz?
- Arama olayını sunucuya göndermez.
- iPhone'a VoIP/CallKit bildirimi göndermez.
- Uygulama kapalıyken kesintisiz izleme garantisi vermez.
- Gerçek arama sesini iPhone'a aktaramaz.

Bunlar için backend adresi/kimlik doğrulama sözleşmesi ve iOS uygulaması ayrıca bağlanmalıdır. Bu nedenle bu sürüm üretim veya mağaza yayınına hazır değildir.

## Derleme
Android Studio'da bu klasörü aç. Gradle senkronizasyonunu tamamla, ardından Samsung A10s'te USB hata ayıklama ile veya APK oluşturarak test et.

Gerekli araçlar: Android Studio, JDK 17, Android SDK 35.

## Güvenlik
Bu projeye gerçek sunucu anahtarı, parola veya kişisel veri eklenmemiştir.
