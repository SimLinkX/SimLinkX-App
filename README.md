<p align="center"><img src="docs/images/icon.svg" width="96" alt="SimLinkX"></p>
<h1 align="center">SimLinkX</h1>
<p align="center">Your Android phone's SIM, on your iPhone and Apple Watch.<br><b>Privacy, at no cost.</b></p>
<p align="center"><a href="https://simlinkx.app/">Website</a> · <a href="https://github.com/SimLinkX/SimLinkX-App/releases/latest">Download for Android</a> · <a href="https://testflight.apple.com/join/TDsTpPAN">iPhone beta</a> · <a href="https://t.me/simlinkx">Telegram</a></p>
<p align="center"><img src="docs/images/iphone-incoming.jpg" width="200" alt="Incoming call"> <img src="docs/images/iphone-messages.jpg" width="200" alt="Messages"> <img src="docs/images/iphone-live.jpg" width="200" alt="Lock Screen"></p>

Calls and texts of the SIM in your Android phone ring and arrive on your iPhone. The two phones talk to each other directly, encrypted, over the hotspot, your Wi-Fi or Bluetooth. No root, no account, no ads, no trackers.

## Guides

| | English | فارسی | Türkçe |
| --- | --- | --- | --- |
| Setup | [Open](docs/en/setup.md) | [باز کردن](docs/fa/setup.md) | [Aç](docs/tr/setup.md) |
| VPN on the iPhone | [Open](docs/en/vpn.md) | [باز کردن](docs/fa/vpn.md) | [Aç](docs/tr/vpn.md) |
| Apple Watch | [Open](docs/en/watch.md) | [باز کردن](docs/fa/watch.md) | [Aç](docs/tr/watch.md) |
| Transparency | [Open](docs/en/transparency.md) | [باز کردن](docs/fa/transparency.md) | [Aç](docs/tr/transparency.md) |
| Questions | [Open](docs/en/faq.md) | [باز کردن](docs/fa/faq.md) | [Aç](docs/tr/faq.md) |

[Tested phones](COMPATIBILITY.md) · [What changed](CHANGELOG.md) · [Translations](translations/) · [Security](SECURITY.md) · [How your data is handled](docs/en/transparency.md)

## On Apple Watch

<img src="docs/images/watch-home.jpg" width="180" align="right" alt="SimLinkX on Apple Watch">

Optional. Needs watchOS 10 or later and SimLinkX on the paired iPhone.

- **Calls on the wrist.** The watch can ring for calls to your Android number. Answer or decline there; you talk on the iPhone or its headphones.
- **Both SIMs at a glance.** Signal, network and the Android phone's battery.
- **Recent calls and messages.** Read the latest texts and answer with a quick reply or dictation.
- **Keypad.** Start a call through either SIM.
- **Watch face widgets (new in 1.0.6).** Signal, battery, missed calls and unread texts on your watch face.

More, with setup: [English](docs/en/watch.md) · [فارسی](docs/fa/watch.md) · [Türkçe](docs/tr/watch.md)

## Your calls and messages never reach us

SimLinkX is a bridge between your two phones. Here is exactly what travels where, what we can see and what we cannot, with the code that decides it.

Full page with every kind of data and every permission: [English](docs/en/transparency.md) · [فارسی](docs/fa/transparency.md) · [Türkçe](docs/tr/transparency.md)

The excerpts below are from the apps and the relay as they ship today.

### 1 · The wake-up is sealed on your Android phone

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

### 2 · The relay only passes it on

```python
# SimLinkX relay · what it does with that wake-up
def push(b):
    token, c = b["token"], b["c"]          # c = the sealed blob above
    payload = {"c": c, "aps": {}}          # passed on to Apple as is
    ...send to Apple Push for this one device...
    stats[f"push {code}"] += 1             # only a counter is kept
# Tokens and payloads are never written to disk. Request logging is off.
```

### 3 · The complete list of addresses the apps contact

```text
Every internet address in the SimLinkX apps (Android and iPhone):

  https://simlinkx.app/api/push       ring the iPhone and Apple Watch (sealed, see above)
  https://simlinkx.app/api/ring       answer, decline and end of a call for the Apple Watch (sealed, while it rings)
  https://simlinkx.app/api/logs       a problem report, only when you tap Send
  https://simlinkx.app/api/feedback   your feedback, only when you tap Send
  https://simlinkx.app/download/      the Android app's update check and download (sends nothing about you)
  https://simlinkx.app/...            these web pages (privacy, help), opened by you

Links such as Telegram or Maps open in their own app, only when you tap them.

Nothing else. No analytics, no ads, no crash reporters, no third-party SDKs.
```

### Independent review

**Security engineers: please check this.** SimLinkX is not fully open source, but the parts that decide your privacy are open to review: security researchers can ask for read access to the link, encryption and relay code through the feedback page. [Ask for a review](https://simlinkx.app/feedback/) · [SECURITY.md](SECURITY.md)

<div dir="rtl">

**مهندسان و پژوهشگران امنیت: لطفاً این بخش را بررسی کنید.** SimLinkX کاملاً متن‌باز نیست، اما بخش‌هایی که حریم خصوصی شما را تعیین می‌کنند قابل بازبینی‌اند: پژوهشگران امنیت می‌توانند از صفحهٔ نظرات، دسترسی خواندن به کد اتصال، رمزگذاری و رله را درخواست کنند. [درخواست بازبینی](https://simlinkx.app/fa/feedback/)

</div>

**Güvenlik mühendisleri: lütfen bunu inceleyin.** SimLinkX tamamen açık kaynak değildir, ancak gizliliğinizi belirleyen bölümler incelemeye açıktır: güvenlik araştırmacıları geri bildirim sayfasından bağlantı, şifreleme ve aktarıcı kodu için okuma erişimi isteyebilir. [İnceleme iste](https://simlinkx.app/tr/feedback/)

## Help us make it better

Call sound works differently on every Android model. If yours has a problem, send a log from the app (Settings › Help us improve › Send logs) and [tell us about your phone](https://github.com/SimLinkX/SimLinkX-App/issues/new/choose). **Issues are public: never post phone numbers, names, messages or log files here.**

## About this repository

This is the public home of SimLinkX: downloads, guides and feedback. The apps' full source code is not published; the parts that decide your privacy are shown above. © 2026 Ali Alipour, all rights reserved ([licence](LICENSE), [open-source notices](THIRD_PARTY_NOTICES.md)).
