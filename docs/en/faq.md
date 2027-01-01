[English](../en/faq.md) · [فارسی](../fa/faq.md) · [Türkçe](../tr/faq.md)

# Questions and answers

Common problems with SimLinkX and how to fix them, step by step.

## Setting up

<a id="denied"></a>

### “App was denied access”, or SimLinkX is grey, when I make it the default phone app

Newer Android versions block this for apps installed from a website instead of a store. You can allow it once, for SimLinkX only.

1. In SimLinkX tap the button that makes it the default phone app. When Android shows “App was denied access”, close the message. Android offers the next step only after this has happened once.
2. Open the phone's Settings › Apps › SimLinkX (the App info page).
3. Tap the ⋮ menu at the top corner and choose “Allow restricted settings”. Confirm with your PIN or fingerprint if Android asks.
4. Go back to SimLinkX and tap the same button again. Now choose SimLinkX as the phone app.

> No “Allow restricted settings” in the menu? Repeat step 1 and open the App info page again right after it. Names differ a little between phone makers. Do this only for apps you trust, and install SimLinkX only from its official sites.

<a id="restricted"></a>

### Android says “Restricted setting”

It is the same protection as above, for example when you turn on Notification access.

1. Open Settings › Apps › SimLinkX.
2. Tap ⋮ at the top and choose “Allow restricted settings”.
3. Turn the setting on again.

<a id="whydefault"></a>

### Why must SimLinkX be the default phone app?

Android lets only the default phone app control calls. With it, you can answer and end calls on the iPhone while the Android phone stays dark and silent. Your SIM, number and texting app do not change, and you can choose your old phone app again at any time in Settings › Apps › Default apps.

<a id="wireless"></a>

### Wireless debugging: where is it and how do I pair it?

SimLinkX uses it once to start call audio. No computer is needed.

1. Connect the Android phone to Wi-Fi.
2. No Developer options? In Settings › About phone tap Build number 7 times (on Samsung: About phone › Software information).
3. In SimLinkX tap Start in the call audio step. Turn on Wireless debugging, then tap “Pair device with pairing code”.
4. Keep that window open, pull down the notifications and type the 6-digit code into SimLinkX's notification.

> The code changes every time the window closes, so do not leave it before you type the code.

<a id="wirelessfail"></a>

### Wireless debugging does not pair

1. Turn off any VPN on the Android phone while you pair. You can turn it on again afterwards.
2. Make sure Wi-Fi is on and connected; mobile data alone is not enough.
3. Turn Wireless debugging off and on, ask for a new code and type it at once.
4. Still nothing? Restart the phone and try again.

> On Android 8 to 10 there is no Wireless debugging: use Settings › Help and diagnostics › TCP debugging in SimLinkX. It needs a computer with a USB cable, again after every restart of the phone.

<a id="install"></a>

### Android does not let me install the APK

Android asks for permission the first time a browser installs an app.

1. Open the downloaded file. When Android asks, tap Settings and allow your browser to install apps, then go back.
2. If Play Protect asks, check that the file came from simlinkx.app or simlinkx.ir before you continue.
3. On Samsung, Auto Blocker (Settings › Security and privacy) stops every app from outside the stores. You decide whether to turn it off for the installation; turn it on again afterwards.

> SimLinkX needs Android 8 or later.

## Connection

<a id="pair"></a>

### The iPhone does not pair with the Android phone

1. Turn on Bluetooth on both phones and keep them close together.
2. On Android open Pair iPhone and show the code. It works once and for five minutes; make a new one if it has expired.
3. Scan it with the iPhone's Camera or inside SimLinkX.
4. On the iPhone allow Bluetooth and Local Network. If you refused them: iPhone Settings › Apps › SimLinkX (on older iOS: Settings › SimLinkX).

<a id="noconnect"></a>

### It was paired, but it no longer connects

1. Open SimLinkX once on both phones.
2. Check that Bluetooth is on and that both phones are on the same Wi-Fi, or the iPhone is on the Android phone's hotspot.
3. On Android check the battery setting of SimLinkX: Unrestricted.
4. On the iPhone run Settings › Health check in SimLinkX; it shows what is missing.
5. Last resort: Settings › Pair again, with a new code.

> After an update of the Android app it can take a while until the iPhone comes back; opening SimLinkX on the iPhone connects it at once.

<a id="drops"></a>

### The connection drops again and again

Most often the Android phone stops the app to save battery, or the phones move between networks.

1. Android: set SimLinkX's battery use to Unrestricted. On Samsung keep it out of Sleeping apps; on Xiaomi, Honor and others allow auto-start.
2. Turn off Battery Saver for a test.
3. Keep the phones in the same room for a test.
4. Turn a VPN off for a test, on both phones.

> Still dropping? Send a report from both phones, so we can see both sides.

<a id="far"></a>

### Does it work when the phones are far apart?

No. The phones talk directly to each other over Bluetooth, a shared Wi-Fi or the Android phone's hotspot, so they must be near each other. For the best sound use Wi-Fi or the hotspot.

<a id="leftbehind"></a>

### Can my iPhone tell me when I leave the Android phone behind?

Yes: Settings › Phone left behind, off at first. If the connection breaks and is not back after 5, 10 or 30 minutes, the iPhone and the Apple Watch tell you. A phone that is switched off looks the same. SimLinkX does not use your location.

> Needs SimLinkX 1.0.14 or later on the iPhone. For now that is the TestFlight version; the App Store version gets it later.

## Calls and sound

<a id="noring"></a>

### The iPhone does not ring

1. Check that SimLinkX is the default phone app on Android and that the iPhone shows Connected.
2. On the iPhone allow notifications for SimLinkX, and check Focus and silent mode.
3. Do not swipe SimLinkX away in the iPhone's app switcher: iOS then limits what it may do in the background.
4. Give the iPhone an internet connection: it helps to wake it for a call.

<a id="nosound"></a>

### The call connects, but there is no sound

1. On Android open SimLinkX: every row under Call audio must be green. If something is stopped, tap the button shown there.
2. Put both phones on the same Wi-Fi, or the iPhone on the Android phone's hotspot.
3. No ringing tone and no voice at all? Close SimLinkX on the iPhone (swipe it away), open it again and repeat the call.
4. Try a call without a Bluetooth headset.
5. On the iPhone run the sound test in Settings › Calls & audio.

> You can always continue the call on the Android phone itself.

<a id="soundstays"></a>

### The app says call sound stays on this phone. Why?

Some phones, mostly with Android 11 or 12, do not allow an app to take the sound of a phone call. SimLinkX tries every way it knows first. If all are refused, it gives the call back to the Android phone, so that you do not lose the conversation.

1. Answer and talk on the Android phone. Ringing, texts, contacts and the call list still work on the iPhone.
2. If the maker offers a software update for the phone, install it. SimLinkX tries again after an update.

> Send us the phone's log from Settings › Help us improve. It shows which way was refused.

<a id="oneway"></a>

### I hear the other side, but they do not hear me

1. On the iPhone allow the microphone for SimLinkX.
2. In the call check that Mute is off.
3. On Android open Settings › Call audio and leave the way your voice is sent on Automatic.
4. Run the sound test on the iPhone (Settings › Calls & audio).

> Some Android models do not let an app send sound into a phone call. Then you can answer and hear on the iPhone, but must speak on the Android phone. The supported phones page shows what was reported for each model.

<a id="restart"></a>

### Call audio stops after the phone restarts

A restart ends the part of SimLinkX that carries the call's sound.

1. Turn on SimLinkX › Settings › Restart call audio after a reboot.
2. Connect the phone to Wi-Fi for a few seconds after a restart; SimLinkX then starts it by itself.
3. Or turn on Wireless debugging once and open SimLinkX.

> If Android has forgotten the pairing, SimLinkX asks you to pair Wireless debugging again.

<a id="choppy"></a>

### The sound is choppy, late or echoes

1. Use Wi-Fi or the Android phone's hotspot instead of Bluetooth.
2. Keep the phones near each other and near the router.
3. For echo, keep the Android phone away from you, or use a headset with the iPhone.

## Texts, contacts and files

<a id="latetext"></a>

### Texts reach the iPhone late

The Android phone wakes the iPhone for each text. That needs the link or an internet connection.

1. Do not swipe SimLinkX away in the iPhone's app switcher.
2. Allow notifications for SimLinkX on the iPhone and keep it online.
3. On Android set SimLinkX's battery use to Unrestricted.
4. Opening SimLinkX on the iPhone brings every waiting text at once.

<a id="sorting"></a>

### How are texts sorted into Personal, Codes, Banking and Advertising?

On your iPhone, by the sender and the words; nothing is sent anywhere. Every text stays under All. Wrong category? Hold the conversation and choose Move to. In Settings › Text categories you choose the buttons and which kinds come without a sound; at first none do.

> Needs SimLinkX 1.0.14 or later on the iPhone. For now that is the TestFlight version; the App Store version gets it later.

<a id="pinned"></a>

### Can I keep a conversation on top of Messages?

Yes: hold it or swipe it to the side and tap Pin. The Apple Watch shows the same order.

> Needs SimLinkX 1.0.14 or later on the iPhone. For now that is the TestFlight version; the App Store version gets it later.

<a id="names"></a>

### Contact names or photos are missing

1. On Android allow Contacts for SimLinkX.
2. On the iPhone open Settings › Contacts, calls & SMS and tap Sync everything again.
3. For photos open Settings › Contact photos and allow access to the iPhone's contacts.

<a id="files"></a>

### Photos or files are not transferred

Files travel only over Wi-Fi, never over Bluetooth.

1. Put both phones on the same Wi-Fi, or the iPhone on the Android phone's hotspot.
2. Allow Local Network for SimLinkX on the iPhone.
3. On the receiving phone open Photos & files in SimLinkX.

> Guest networks and some public Wi-Fi keep devices apart; the hotspot works there.

## Windows

<a id="winjvm"></a>

### Windows shows “Failed to launch JVM”, or nothing opens

This was a fault in version 1.0.1 and earlier. It happened on computers with Java Access Bridge switched on, or with a Windows user name in Persian, Turkish or other non-English letters. Version 1.0.2 fixes both.

1. Download the installer of version 1.0.2 or later from simlinkx.app, simlinkx.ir or our GitHub page.
2. Install it over the old version. Your pairing and settings stay.
3. Open SimLinkX again. If the error is still there, send us a message on the site with your Windows version.

> The Microsoft Store version gets the update after Microsoft's review.

<a id="wincamera"></a>

### The computer's camera reads the code, but pairing does not go on

This was a fault in the Windows app 1.0.1.

1. Install version 1.0.2 or later over the old one.
2. On Android make a new code and show it to the camera again.
3. Without a camera: copy the pairing code as text, or open a picture of it.

> Keep the phone and the computer on one Wi-Fi and turn off a VPN if they do not find each other.

## Mac

<a id="macwhich"></a>

### Which Macs can run SimLinkX?

Macs with Apple silicon (M1 or later) and macOS 13 or later. Intel Macs are not supported yet.

1. Open the Apple menu and choose About This Mac.
2. Chip must say Apple M1 or later, and macOS must be 13 or later.

> The Mac app is a beta. Pairing, calls, texts and notifications have not been tried with a real phone on a Mac yet.

<a id="macfind"></a>

### The Mac does not find my phone, or nobody hears me

macOS asks for the local network and the microphone once. If you chose Don't Allow, the app cannot use them.

1. Open System Settings › Privacy & Security.
2. Turn on SimLinkX under Microphone, and under Local Network if that page is there (macOS 15 or later).
3. Quit SimLinkX with ⌘Q and open it again.
4. Keep the Mac and the phone on one Wi-Fi or on the phone's hotspot, and turn off a VPN for a moment.

> For scanning the code, SimLinkX must be on under Camera too. You can also paste a screenshot of the code.

## Privacy and support

<a id="cut"></a>

### What works when the international internet is cut?

Calls, voice and texts go straight between your devices over Bluetooth or your Wi-Fi, so they need no internet.

1. Leave Bluetooth on, and both phones on the same Wi-Fi or hotspot, also when it has no internet.
2. Do not swipe SimLinkX away in the iPhone's app switcher. Without Apple's servers only your Android phone can wake it.
3. For downloads, this help and problem reports use simlinkx.ir. It is in Iran and works without simlinkx.app.
4. If an update in the Android app stays at 0%, download the file from simlinkx.ir and install it over the present version.

> If Apple's servers are out of reach, a closed iPhone app does not ring, the Apple Watch may stay silent, and the iPhone app cannot be installed or updated.

<a id="private"></a>

### Can SimLinkX read my calls and texts?

No. Call sound, texts and contacts go encrypted and directly between your own devices. Only a locked notice that wakes the iPhone passes through our server, and we cannot open it. There is no account, no advertising and no tracker.

<a id="lock"></a>

### Can I lock SimLinkX with Face ID?

Yes: Settings › App lock. SimLinkX then asks for Face ID, Touch ID or the iPhone's passcode at once, after 1 or after 5 minutes away. Calls, notifications and the watch go on without it. While the lock is on, notifications show who wrote but not the text; you can turn that off. SimLinkX never sees your face or finger: iOS only answers yes or no.

> Needs SimLinkX 1.0.14 or later on the iPhone. For now that is the TestFlight version; the App Store version gets it later.

<a id="report"></a>

### My problem is not here. How do I get help?

1. Run the Health check in SimLinkX on the phone with the problem.
2. Repeat the problem, then send a report at once: iPhone: Settings › Send logs to improve SimLinkX. Android: Settings › Help us improve.
3. Write in a sentence what you did, what happened and at what time.

> Reports hold no phone numbers, names, message text or keys.
