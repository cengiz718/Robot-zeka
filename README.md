# AKILLI ZEKA

**ZEKOBOT** eşliğinde 5–10 yaş çocuklar için çevrimdışı odaklı zeka ve öğrenme uygulaması.

## Proje durumu
Bu depo, önceki `Ak-ll-` deposundan bağımsız ve sıfırdan açılmıştır.

- Android: Kotlin + Jetpack Compose
- Minimum Android: 7.0 (API 24)
- Yaş grupları: 5–6, 7–8, 9–10
- Oyun havuzu: 1.000 parametreli etkinlik şablonu (henüz 1.000 ayrı, editoryal olarak doğrulanmış oyun değildir)
- İlk sürüm: temel oyun akışı, kategori seçimi ve yerel oturum puanı
- CI: GitHub Actions ile debug APK derleme

## Derleme
Android Studio ile projeyi açıp Gradle senkronizasyonu yaptıktan sonra `app` yapılandırmasını çalıştırın.

GitHub Actions, `main` dalına her push işleminde debug APK üretmeyi dener. Başarılı derlemede APK, workflow artifact olarak yayımlanır.

## Çocuk güvenliği
İlk sürümde reklam, sohbet, konum izleme, kamera veya mikrofon izni yoktur. İleride eklenecek veli raporları gelişim gözlemi sunar; IQ veya klinik tanı iddiasında bulunmaz.

## Yol haritası
1. Temel Android uygulaması ve oyun akışı
2. Kalıcı yerel ilerleme ve veli paneli
3. Erişilebilirlik, seslendirme ve içerik doğrulaması
4. Optimize edilmiş 3D ZEKOBOT varlığı ve 3D dünyalar
5. Cihaz testleri ve sürüm imzalama


## CI durumu
İlk otomatik Android derleme kontrolü, temel proje dosyaları eklendikten sonraki commit ile tetiklenir.
