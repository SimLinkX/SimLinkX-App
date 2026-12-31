[English](../en/transparency.md) · [فارسی](../fa/transparency.md) · [Türkçe](../tr/transparency.md)

# Your calls and messages never reach us

SimLinkX is a bridge between your two phones. Here is exactly what travels where, what we can see and what we cannot, with the code that decides it.

## What leaves your phones

| What | Where it goes | Can we read it? | When |
| --- | --- | --- | --- |
| Call audio (both directions) | Straight between your two phones | No — it never passes through us | Every call |
| Text messages and delivery reports | Straight between your two phones | No | Always |
| Contacts, photos of contacts, call history | Straight between your two phones | No | Always |
| Photos and files you share | Straight between your two phones over Wi-Fi | No | When you send them |
| Apple Watch: status, recent calls, latest messages | From your iPhone to your own paired watch, over Apple's encrypted watch link | No | While the watch app is installed |
| The iPhone's internet, when you use the Android phone's VPN | Straight to your Android phone, then into your own VPN app | No | Only while you have it on |
| Wake-up for an incoming call | Our relay → Apple → your iPhone and your Apple Watch | No — sealed with keys that only your own devices have (AES-256-GCM) | Once per incoming call |
| Your answer or decline on the Apple Watch, and that the call was answered or ended | Your watch ↔ our relay ↔ your phones | No — sealed with the watch's own key; in memory only, for about a minute | While the watch rings |
| Problem report (logs) | Our server | Yes, but numbers, names, message text, e-mail, addresses and keys are removed on your phone first | Only when you read it and tap Send |
| Feedback | Our server | Yes (e-mail is optional) | Only when you send it |

## What we never collect

- The content of any call or message
- Your contacts, call history or photos
- Your internet traffic, also when the iPhone uses the Android phone's VPN
- Your location
- Advertising IDs, analytics or trackers of any kind
- An account: there is no sign-up, no password, no profile
- Anything in the background without you tapping Send

## See it in the code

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

## Check it yourself

- **iPhone:** Settings › Privacy & Security › App Privacy Report shows every domain SimLinkX contacts: only simlinkx.app, simlinkx.ir when that one does not answer, and Apple.
- **Android:** Any network monitor app (for example PCAPdroid) shows the same: only our two addresses, simlinkx.app and simlinkx.ir, and only for the uses listed above.
- **Airplane test:** Join both phones to one Wi-Fi with no internet: calls, audio and messages keep working. Nothing needs us.

## Independent review

**Security engineers: please check this.** SimLinkX is not fully open source, but the parts that decide your privacy are open to review: security researchers can ask for read access to the link, encryption and relay code through the feedback page. [Ask for a review](https://simlinkx.app/feedback/) · [SECURITY.md](../../SECURITY.md)

## Why each permission is needed

Every permission serves the bridge between your own two phones. None of them sends anything to us.

### Android app

- **Phone, call log, answer calls:** Ring the iPhone for calls, answer and end them from the iPhone, show your call history
- **SMS:** Show and send your texts from the iPhone, delivery reports
- **Contacts:** Show names and photos of callers on the iPhone
- **Bluetooth and nearby devices:** The link to your iPhone when Wi-Fi is not available
- **Wi-Fi state:** The fast encrypted link to your iPhone on the same Wi-Fi or hotspot
- **Notifications:** Tell you the bridge is running; mark messages read
- **Wireless debugging (your choice):** Route call audio to the iPhone without root. Off unless you turn it on

### iPhone app

- **Bluetooth:** Find and stay linked to your Android phone
- **Local network:** The fast Wi-Fi link to your Android phone
- **Microphone:** Your voice in calls
- **Contacts (optional):** Show the photos you saved on the iPhone
- **Camera:** Scan the pairing code once
- **Photos (add only):** Save photos you receive, when you ask
