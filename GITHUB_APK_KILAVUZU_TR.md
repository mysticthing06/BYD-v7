# GitHub üzerinden APK oluşturma

Bu depo, Android Studio gerektirmeden GitHub Actions ile debug APK üretir.

## GitHub'a yükleme
1. GitHub'da **New repository** ile boş bir depo oluşturun. Örn. `SealU-Companion`.
2. Bu ZIP'i bilgisayarınızda çıkarın.
3. Çıkan `SealU_Companion_v0.7_Pro` klasörünün içindeki tüm dosya ve klasörleri (özellikle `.github` klasörünü) deponun ana dizinine yükleyin. ZIP dosyasının kendisini yüklemeyin.
4. GitHub'da **Add file → Upload files** yoluyla dosyaları yükleyip **Commit changes** deyin. Alternatif olarak GitHub Desktop kullanabilirsiniz.
5. Depoda **Actions** sekmesine girin. `Build Seal U Companion APK` iş akışı otomatik başlamalıdır. Başlamazsa **Run workflow** seçin.
6. İşlem yeşil tik ile tamamlanınca çalışmanın sayfasının altındaki **Artifacts** bölümünden `SealU-Companion-debug-APK` dosyasını indirin.
7. ZIP içindeki `app-debug.apk` dosyasını Android tabletinize/uyumlu Android multimedya ünitesine aktarın ve yükleyin. Android, bilinmeyen kaynaklardan yükleme izni isteyebilir.

## Önemli uyumluluk notu
Bu proje Android uygulamasıdır; Android 8.0 (API 26) ve üzerini hedefleyen cihazlarda derlenir. Ancak BYD'nin fabrika multimedya ekranı Android tabanlı olsa bile her model/yazılım sürümü dışarıdan APK yüklemeyi desteklemez. Android Auto üzerinden de sıradan APK'lar doğrudan kurulmaz. Aracın ekranına yüklenebileceği henüz doğrulanmış değildir. Önce Android tablet veya APK yüklemeye izin veren bir Android ünite üzerinde deneyin.

## Bu APK'da şu an çalışanlar / çalışmayanlar
- Yatay Compose arayüzü ve menüler: mevcut prototip.
- Kullanıcı izniyle cihazın konumunu okuma: mevcut.
- Batarya, menzil ve hız kartları: örnek/demo değerleridir, BYD'den okunmaz.
- BYD telemetrisi, klima/kilit kontrolü, fabrika 360° kamera, gerçek navigasyon ve harici uygulama başlatma: henüz entegre değildir.

Bu nedenle APK'nın kurulması, aracın verilerine veya araç kontrol sistemlerine bağlandığı anlamına gelmez. Doğrulanmamış CAN komutları gönderilmez.
