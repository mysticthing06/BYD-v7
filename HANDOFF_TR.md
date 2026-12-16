# Arkadaşa teslim notu — Seal U Companion v0.7 Pro

## Bu paketin durumu
Bu, Android Studio'da açılmak üzere hazırlanmış bir **başlangıç kaynak projesidir**. APK değildir. ZIP dosyasının açılabilirliği kontrol edilmiştir; Android derlemesi yapılmamıştır. Lütfen ilk iş olarak Android Studio'da Gradle Sync ve Debug APK derlemesi yapın. Hata çıkarsa hata metnini aynen kaydedin.

## Kullanıcı hedefi
- Araç: BYD Seal U EV
- Harici cihaz: Android tablet
- Kamera: fabrikadan gelen 360 derece kamera sistemi
- Ek hedef ekran: aracın kendi multimedya ekranı (Android olduğu belirtiliyor; APK yükleme/ADB erişimi henüz doğrulanmadı)
- İstenen: profesyonel arayüz, uygulama başlatıcısı, 36/40 hücreli özelleştirilebilir düzen, split-screen, gerçek navigasyon, gerçek araç telemetrisi, 360 kamera kayıt, uzaktan araç kontrolü, aile güvenliği ve Türkçe sesli asistan.

## Öncelikli teknik doğrulama sırası
1. Android Studio Gradle Sync ve debug build.
2. Tablet marka/modeli, Android sürümü, çözünürlüğü ve RAM'i.
3. Araç multimedya ekranında üçüncü taraf APK yükleme ve geliştirici/ADB erişimi mümkün mü?
4. Seal U EV model yılı ve satış pazarı.
5. BYD'nin bu araç sürümünde erişilebilir resmi API/SDK veya onaylı telemetri/komut arayüzü var mı?
6. Fabrika 360° kamera sisteminin dışarıya video akışı verip vermediği; kayıt API'si bulunup bulunmadığı.
7. Harici uygulama başlatma için Android package visibility ve Intent çözümü; split-screen için Android sürüm/cihaz desteği.

## Gerçekleştirilmiş prototipler
- Compose yatay tablet kabuğu
- Demo ana ekran
- Android konum izni ve LocationManager ile koordinat alma
- Örnek uygulama kutucukları
- İki panelli split-screen maketi
- 36/40 hücre hedef ayarı (şimdilik prototip)

## Gerçekleştirilmemiş özellikler
Gerçek araç verisi/komutları, fabrika kameralarına erişim, kabin kamerası/mikrofonu, gerçek harita ve rota, uygulamaları gerçekten açma, gerçek Android split-screen, sesli asistan, kadran aktarımı ve kalıcı sürükle-bırak düzen.

## Kritik not
Ekrandaki demo yüzdeleri ve menzil gerçek araçtan gelmez. Proje şu an BYD'ye bağlanmaz. Kullanıcıya bunları çalışıyor gibi sunmayın. Araç ağına rastgele CAN komutu göndermeyin.
