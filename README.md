# Seal U Companion v0.7 Pro — başlangıç kaynak projesi

Bu paket bir **Android Studio kaynak projesidir; APK değildir**. Proje ZIP bütünlüğü kontrol edilmiştir ancak bu ortamda Android SDK/Gradle ile derlenmemiş ve gerçek cihazda test edilmemiştir.

## Açılan işlevler
- Compose tabanlı yatay tablet arayüzü
- Genel bakış ekranı; demo verileri açıkça işaretlenir
- Android konum izni isteme ve GPS/Network sağlayıcısından koordinat okuma
- Uygulamalarım için örnek kutucuk ızgarası ve sütun seçimi
- Bölünmüş ekran için uygulama içi iki panel prototipi
- 36/40 hücre hedefi ayarı prototipi

## Henüz yapılmayanlar
- Gerçek BYD hız/batarya/menzil/şarj verisi
- BYD kapı kilidi, klima, cam ve sunroof kontrolü
- Fabrika 360° kamera akışına erişim ve kayıt
- Kabin kamerası/mikrofonu canlı erişimi
- Gerçek harita, rota ve sesli navigasyon
- Harici Android uygulamalarını ızgaradan gerçekten başlatma
- Başka uygulamaları uygulama içine gömme veya sistem seviyesinde split-screen
- Araç gösterge/kadran entegrasyonu
- Sesli komut motoru
- Kalıcı sürükle-bırak yerleşim editörü

Bu özellikler sırf ekranda buton göstermekle çalışmaz; ilgili Android izinleri, uygulama paketleri, servis/API erişimi, araç donanımı ve üretici desteği gerekir.

## Android Studio'da açma
1. ZIP'i çıkarın.
2. Android Studio'da `Open` seçip `SealU_Companion_v0.7_Pro` klasörünü açın.
3. JDK 17 kullanın.
4. Android SDK Platform 36'nın kurulu olduğundan emin olun.
5. Gradle senkronizasyonunu çalıştırın.
6. Önce tablet/emülatörde derleme ve açılış testi yapın.

Bu pakette Gradle Wrapper dosyaları yoktur. Android Studio yerel Gradle dağıtımını kullanabilir; ekip isterse `gradle wrapper` ile wrapper ekleyebilir.

## Bilinen sınırlar
- Uygulama yatay yönelime ayarlanmıştır.
- Konum izni kullanıcı tarafından verilmelidir. GPS kapalıysa konum alınamaz.
- Konum ekranı koordinat gösterir; harita/rota göstermez.
- Batarya ve menzil örnek değerleri demo niteliğindedir.
- Araç kontrol komutları gönderilmez.

## Güvenlik
Araç kilidi, klima, cam, sunroof veya kamera sistemlerine doğrulanmamış CAN komutları göndermeyin. Önce BYD'nin resmi entegrasyon olanakları ve aracın tam model/yıl/pazar sürümü doğrulanmalıdır. Kamera ve kabin mikrofonu yalnızca bilgilendirme ve açık rıza ile kullanılmalıdır. Sürüş sırasında video izleme sürücüye sunulmamalıdır.
