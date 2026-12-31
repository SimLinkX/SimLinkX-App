[English](../en/transparency.md) · [فارسی](../fa/transparency.md) · [Türkçe](../tr/transparency.md)

<div dir="rtl">

# ‏تماس‌ها و پیام‌های شما هرگز به ما نمی‌رسد

‏SimLinkX یک پل میان دو گوشی خود شماست. اینجا دقیقاً نشان داده‌ایم چه چیزی کجا می‌رود، چه چیزی را می‌بینیم و چه چیزی را نه — همراه با همان کدی که این را تعیین می‌کند.

## ‏چه چیزی از گوشی‌های شما خارج می‌شود

| چه چیزی | کجا می‌رود | ما می‌توانیم بخوانیم؟ | چه زمانی |
| --- | --- | --- | --- |
| صدای تماس (هر دو طرف) | مستقیم میان دو گوشی شما | نه — هرگز از ما عبور نمی‌کند | هر تماس |
| پیامک‌ها و گزارش تحویل | مستقیم میان دو گوشی شما | نه | همیشه |
| مخاطبین، عکس مخاطبین، سابقهٔ تماس | مستقیم میان دو گوشی شما | نه | همیشه |
| عکس و فایلی که می‌فرستید | مستقیم میان دو گوشی از راه وای‌فای | نه | وقتی خودتان بفرستید |
| اپل واچ: وضعیت، تماس‌های اخیر، آخرین پیام‌ها | از آیفون شما به ساعت جفت‌شدهٔ خودتان، از راه اتصال رمزگذاری‌شدهٔ اپل | نه | تا وقتی اپ ساعت نصب است |
| اینترنت آیفون، وقتی از VPN گوشی اندروید استفاده می‌کنید | مستقیم به گوشی اندروید شما و بعد به برنامهٔ VPN خودتان | نه | فقط تا وقتی روشنش کرده‌اید |
| بیدار کردن آیفون برای تماس ورودی | رلهٔ ما ← اپل ← آیفون و اپل واچ شما | نه — با کلیدهایی مهروموم می‌شود که فقط دستگاه‌های خودتان دارند (AES-256-GCM) | یک بار برای هر تماس ورودی |
| جواب یا رد شما روی اپل واچ، و خبر جواب داده شدن یا پایان تماس | ساعت شما ↔ رلهٔ ما ↔ گوشی‌های شما | نه — با کلید خود ساعت مهروموم می‌شود؛ فقط در حافظه و حدود یک دقیقه | تا وقتی ساعت زنگ می‌خورد |
| گزارش مشکل (لاگ) | سرور ما | بله، ولی شماره‌ها، نام‌ها، متن پیام، ایمیل، آدرس‌ها و کلیدها قبل از ارسال روی گوشی شما حذف می‌شوند | فقط وقتی آن را بخوانید و «ارسال» را بزنید |
| نظر و پیشنهاد | سرور ما | بله (ایمیل اختیاری است) | فقط وقتی بفرستید |

## ‏آنچه هرگز جمع نمی‌کنیم

- ‏محتوای هیچ تماس یا پیامی
- ‏مخاطبین، سابقهٔ تماس یا عکس‌های شما
- ‏ترافیک اینترنت شما، حتی وقتی آیفون از VPN گوشی اندروید استفاده می‌کند
- ‏موقعیت مکانی شما
- ‏شناسهٔ تبلیغاتی، آنالیتیکس یا هر نوع ردیاب
- ‏حساب کاربری: نه ثبت‌نام، نه رمز، نه پروفایل
- ‏هیچ چیزی در پس‌زمینه بدون اینکه خودتان «ارسال» را بزنید

## ‏در خود کد ببینید

‏بخش‌های زیر از همان کدی است که امروز در اپ‌ها و رله اجرا می‌شود.

### ۱ · سیگنال بیدارباش روی گوشی اندروید شما مهروموم می‌شود

<div dir="ltr">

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

</div>

### ۲ · رله فقط آن را عبور می‌دهد

<div dir="ltr">

```python
# SimLinkX relay · what it does with that wake-up
def push(b):
    token, c = b["token"], b["c"]          # c = the sealed blob above
    payload = {"c": c, "aps": {}}          # passed on to Apple as is
    ...send to Apple Push for this one device...
    stats[f"push {code}"] += 1             # only a counter is kept
# Tokens and payloads are never written to disk. Request logging is off.
```

</div>

### ۳ · فهرست کامل آدرس‌هایی که اپ‌ها به آن وصل می‌شوند

<div dir="ltr">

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

</div>

## ‏خودتان بررسی کنید

- **‏آیفون:** تنظیمات › Privacy & Security › App Privacy Report همهٔ دامنه‌هایی را که SimLinkX به آن وصل می‌شود نشان می‌دهد: فقط simlinkx.app، وقتی جواب ندهد simlinkx.ir، و اپل.
- **‏اندروید:** هر اپ مانیتور شبکه (مثلاً PCAPdroid) همین را نشان می‌دهد: فقط دو آدرس خودمان، simlinkx.app و simlinkx.ir، و فقط برای همان کارهای فهرست بالا.
- **‏آزمایش بدون اینترنت:** هر دو گوشی را به یک وای‌فای بدون اینترنت وصل کنید: تماس، صدا و پیامک همچنان کار می‌کند. هیچ چیزی به ما نیاز ندارد.

## ‏بازبینی مستقل

**‏مهندسان و پژوهشگران امنیت: لطفاً این بخش را بررسی کنید.** SimLinkX کاملاً متن‌باز نیست، اما بخش‌هایی که حریم خصوصی شما را تعیین می‌کنند قابل بازبینی‌اند: پژوهشگران امنیت می‌توانند از صفحهٔ نظرات، دسترسی خواندن به کد اتصال، رمزگذاری و رله را درخواست کنند. [درخواست بازبینی](https://simlinkx.app/fa/feedback/) · [SECURITY.md](../../SECURITY.md)

## ‏هر دسترسی برای چیست

‏همهٔ دسترسی‌ها فقط برای پل میان دو گوشی خود شماست. هیچ‌کدام چیزی برای ما نمی‌فرستد.

### ‏اپ اندروید

- **‏تلفن، سابقهٔ تماس، پاسخ به تماس:** زنگ زدن آیفون برای تماس‌ها، جواب دادن و قطع از روی آیفون، نمایش سابقهٔ تماس
- **‏پیامک:** نمایش و ارسال پیامک‌ها از آیفون، گزارش تحویل
- **‏مخاطبین:** نمایش نام و عکس تماس‌گیرنده روی آیفون
- **‏بلوتوث و دستگاه‌های نزدیک:** اتصال به آیفون وقتی وای‌فای در دسترس نیست
- **‏وضعیت وای‌فای:** اتصال سریع و رمزگذاری‌شده به آیفون روی یک وای‌فای یا هات‌اسپات
- **‏اعلان‌ها:** اطلاع از فعال بودن پل؛ خوانده‌شدن پیام‌ها
- **‏وایرلس دیباگینگ (به انتخاب شما):** انتقال صدای تماس به آیفون بدون روت. تا خودتان روشن نکنید خاموش است

### ‏اپ آیفون

- **‏بلوتوث:** پیدا کردن گوشی اندروید و متصل ماندن به آن
- **‏شبکهٔ محلی:** اتصال سریع وای‌فای به گوشی اندروید
- **‏میکروفون:** صدای شما در تماس
- **‏مخاطبین (اختیاری):** نمایش عکس‌هایی که روی آیفون ذخیره کرده‌اید
- **‏دوربین:** اسکن یک‌بارهٔ کد جفت‌سازی
- **‏عکس‌ها (فقط افزودن):** ذخیرهٔ عکس‌های دریافتی، وقتی خودتان بخواهید

</div>
