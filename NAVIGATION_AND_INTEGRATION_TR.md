# Entegrasyon planı ve kabul testleri

## Navigasyon
- Konum izni reddedilirse kullanıcıya açık durum göster.
- GPS açık alanda gerçek koordinat doğrula.
- Harita sağlayıcısı ve lisans/API anahtarı kararlaştırılmadan harita ekranını tamamlanmış sayma.
- Rota, yeniden rota, sesli yönlendirme ve arka plan konum kullanımını ayrı test et.

## Uygulama başlatıcı
- Kurulu uygulamaları güvenli biçimde listele.
- Android package visibility kurallarına uy.
- Uygulamanın launch intent'i varsa aç; yoksa kullanıcıya anlaşılır uyarı ver.
- Uygulama listesi ve yerleşim tercihini kalıcı sakla.

## Split-screen
- Önce uygulama içi iki panelin gerçek içeriklerle çalışmasını sağla.
- Harici uygulamayı uygulama içine gömmeyi Android'in genel bir özelliği gibi varsayma.
- Gerçek çoklu pencere için cihazın Android sürümünü ve üretici kısıtlarını test et.

## Araç verisi
- BYD tarafından desteklenen resmi arayüz veya araç özelinde doğrulanmış arayüz olmadan gerçek veri iddiasında bulunma.
- Hız, batarya, SOC, menzil ve şarj değerlerini kaynak, güncelleme zamanı ve hata durumu ile göster.
- Kilit, klima, cam, sunroof komutları için kimlik doğrulama, yetki, onay, zaman aşımı ve güvenli hata yönetimi tasarla.

## Kamera ve aile güvenliği
- Fabrika 360° sisteminin uygulamaya açık video çıkışı olup olmadığını doğrula.
- Video kaydı, saklama, döngüsel silme ve olay klibi koruma mekanizmasını ancak gerçek video kaynağı elde edilince geliştir.
- Kabin kamerası/mikrofonu için görünür kayıt göstergesi ve araç kullanan kişinin açık bilgisi/onayı şart.
- Sürüş sırasında sürücünün video izlemesini engelle.

## Kabul testi
- [ ] Gradle Sync başarılı
- [ ] Debug APK başarılı
- [ ] Tablet yatay açılış
- [ ] Konum izni kabul/ret senaryoları
- [ ] GPS kapalı senaryosu
- [ ] Uygulama ızgarası farklı çözünürlüklerde
- [ ] İki panel yerleşimi
- [ ] Demo verilerinin gerçek veri olmadığının görünür olması
- [ ] Araç bağlantısı yokken kontrol düğmelerinin komut göndermemesi
