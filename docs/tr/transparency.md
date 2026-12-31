[English](../en/transparency.md) · [فارسی](../fa/transparency.md) · [Türkçe](../tr/transparency.md)

# Aramalarınız ve mesajlarınız bize asla ulaşmaz

SimLinkX, kendi iki telefonunuz arasında bir köprüdür. Neyin nereye gittiğini, neyi görebildiğimizi ve göremediğimizi, buna karar veren kodla birlikte burada gösteriyoruz.

## Telefonlarınızdan ne çıkar

| Ne | Nereye gider | Okuyabilir miyiz? | Ne zaman |
| --- | --- | --- | --- |
| Arama sesi (iki yönde) | Doğrudan iki telefonunuz arasında | Hayır — bizden hiç geçmez | Her aramada |
| Mesajlar ve iletim raporları | Doğrudan iki telefonunuz arasında | Hayır | Her zaman |
| Kişiler, kişi fotoğrafları, arama geçmişi | Doğrudan iki telefonunuz arasında | Hayır | Her zaman |
| Paylaştığınız fotoğraf ve dosyalar | Wi-Fi üzerinden doğrudan iki telefon arasında | Hayır | Siz gönderdiğinizde |
| Apple Watch: durum, son aramalar, son mesajlar | iPhone'unuzdan kendi eşleşmiş saatinize, Apple'ın şifreli saat bağlantısıyla | Hayır | Saat uygulaması yüklü olduğu sürece |
| Android telefonun VPN'ini kullanırken iPhone'un interneti | Doğrudan Android telefonunuza, sonra kendi VPN uygulamanıza | Hayır | Yalnızca siz açıkken |
| Gelen arama için uyandırma | Aktarıcımız → Apple → iPhone'unuz ve Apple Watch'unuz | Hayır — yalnızca kendi cihazlarınızda olan anahtarlarla mühürlenir (AES-256-GCM) | Her gelen aramada bir kez |
| Apple Watch'taki cevabınız veya reddiniz ve aramanın cevaplandığı ya da bittiği bilgisi | Saatiniz ↔ aktarıcımız ↔ telefonlarınız | Hayır — saatin kendi anahtarıyla mühürlenir; yalnızca bellekte, yaklaşık bir dakika | Saat çalarken |
| Sorun raporu (kayıtlar) | Sunucumuz | Evet, ama numaralar, adlar, mesaj metni, e-posta, adresler ve anahtarlar önce telefonunuzda silinir | Yalnızca okuyup Gönder'e dokunduğunuzda |
| Geri bildirim | Sunucumuz | Evet (e-posta isteğe bağlı) | Yalnızca gönderdiğinizde |

## Asla toplamadıklarımız

- Hiçbir aramanın veya mesajın içeriği
- Kişileriniz, arama geçmişiniz veya fotoğraflarınız
- İnternet trafiğiniz; iPhone, Android telefonun VPN'ini kullanırken de
- Konumunuz
- Reklam kimlikleri, analiz veya herhangi bir izleyici
- Hesap: kayıt yok, şifre yok, profil yok
- Siz Gönder'e dokunmadan arka planda hiçbir şey

## Kodda görün

Aşağıdaki parçalar, bugün uygulamalarda ve aktarıcıda çalışan koddandır.

### 1 · Uyandırma Android telefonunuzda mühürlenir

```kotlin
// Android app · the incoming-call wake-up, sealed before it leaves the phone
internal fun seal(key: ByteArray, plain: ByteArray): String {
    val nonce = ByteArray(12).also(rnd::nextBytes)        // rnd = SecureRandom
    val c = Cipher.getInstance("AES/GCM/NoPadding")
    c.init(Cipher.ENCRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(128, nonce))
    c.updateAAD(AAD)
    return Base64.encodeToString(nonce + c.doFinal(plain), Base64.NO_WRAP)
}
// `key` is 256 bits, made on YOUR iPhone and handed to your Android phone over the
// encrypted link when you pair. We never receive it.
```

### 2 · Aktarıcı onu yalnızca iletir

```python
# SimLinkX relay · what it does with that wake-up
def push(b):
    token, c = b["token"], b["c"]          # c = the sealed blob above
    payload = {"c": c, "aps": {}}          # passed on to Apple as is
    ...send to Apple Push for this one device...
    stats[f"push {code}"] += 1             # only a counter is kept
# Tokens and payloads are never written to disk. Request logging is off.
```

### 3 · Uygulamaların bağlandığı adreslerin tam listesi

```text
Every internet address in the SimLinkX apps (Android and iPhone):

  https://simlinkx.app/api/push       ring the iPhone and Apple Watch (sealed, see above)
                                      or wake the iPhone app silently when Bluetooth cannot reach it (empty, from 1.0.14)
  https://simlinkx.app/api/ring       answer, decline and end of a call for the Apple Watch (sealed, while it rings)
  https://simlinkx.app/api/logs       a problem report, only when you tap Send
  https://simlinkx.app/api/feedback   your feedback, only when you tap Send
  https://simlinkx.app/download/      the Android app's update check (three times a day, can be turned off) and download (sends nothing about you)
  https://simlinkx.app/...            these web pages (privacy, help), opened by you

Only when simlinkx.app does not answer (from version 1.0.10), our official address inside Iran:

  https://simlinkx.ir/api/push, /api/ring       hands the same sealed bytes on to simlinkx.app
  https://simlinkx.ir/api/logs, /api/feedback   the same report or feedback, only when you tap Send
  https://simlinkx.ir/download/, /...           the same update check, download and web pages

Links such as Telegram or Maps open in their own app, only when you tap them.

Nothing else. No analytics, no ads, no crash reporters, no third-party SDKs.
```

## Kendiniz kontrol edin

- **iPhone:** Ayarlar › Gizlilik ve Güvenlik › Uygulama Gizlilik Raporu, SimLinkX'in bağlandığı her alan adını gösterir: yalnızca simlinkx.app, o yanıt vermezse simlinkx.ir ve Apple.
- **Android:** Herhangi bir ağ izleme uygulaması (ör. PCAPdroid) aynısını gösterir: yalnızca iki adresimiz, simlinkx.app ve simlinkx.ir, ve yalnızca yukarıda listelenen kullanımlar için.
- **İnternetsiz test:** İki telefonu internetsiz tek bir Wi-Fi'a bağlayın: aramalar, ses ve mesajlar çalışmaya devam eder. Hiçbir şey bize ihtiyaç duymaz.

## Bağımsız inceleme

**Güvenlik mühendisleri: lütfen bunu inceleyin.** SimLinkX tamamen açık kaynak değildir, ancak gizliliğinizi belirleyen bölümler incelemeye açıktır: güvenlik araştırmacıları geri bildirim sayfasından bağlantı, şifreleme ve aktarıcı kodu için okuma erişimi isteyebilir. [İnceleme iste](https://simlinkx.app/tr/feedback/) · [SECURITY.md](../../SECURITY.md)

## Her izin ne için

Her izin yalnızca kendi iki telefonunuz arasındaki köprü içindir. Hiçbiri bize bir şey göndermez.

### Android uygulaması

- **Telefon, arama geçmişi, aramaları yanıtlama:** Aramalarda iPhone'u çaldırmak, iPhone'dan yanıtlayıp kapatmak, arama geçmişini göstermek
- **SMS:** Mesajlarınızı iPhone'da göstermek ve göndermek, iletim raporları
- **Kişiler:** Arayanın adını ve fotoğrafını iPhone'da göstermek
- **Bluetooth ve yakındaki cihazlar:** Wi-Fi yokken iPhone'a bağlantı
- **Wi-Fi durumu:** Aynı Wi-Fi veya hotspot üzerinde iPhone'a hızlı şifreli bağlantı
- **Bildirimler:** Köprünün çalıştığını bildirmek; mesajları okundu işaretlemek
- **Kablosuz hata ayıklama (sizin seçiminiz):** Arama sesini root olmadan iPhone'a yönlendirmek. Siz açmadıkça kapalı

### iPhone uygulaması

- **Bluetooth:** Android telefonunuzu bulmak ve bağlı kalmak
- **Yerel ağ:** Android telefonunuza hızlı Wi-Fi bağlantısı
- **Mikrofon:** Aramalarda sesiniz
- **Kişiler (isteğe bağlı):** iPhone'da kaydettiğiniz fotoğrafları göstermek
- **Kamera:** Eşleştirme kodunu bir kez taramak
- **Fotoğraflar (yalnızca ekleme):** Aldığınız fotoğrafları istediğinizde kaydetmek
