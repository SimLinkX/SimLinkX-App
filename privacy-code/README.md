# The code that decides your privacy

Short excerpts of the code that ships in SimLinkX, shortened only by leaving out unrelated lines. They show what leaves the phones and in which form; they do not run on their own.

- [SealedCallSignal.kt](SealedCallSignal.kt): the incoming-call signal is sealed on the Android phone
- [OpenCallSignal.swift](OpenCallSignal.swift): only the paired iPhone can open it again
- [relay_push.py](relay_push.py): what our server does with it
- [internet-addresses.txt](internet-addresses.txt): every internet address in the apps

Explained: [English](../docs/en/transparency.md) · [فارسی](../docs/fa/transparency.md) · [Türkçe](../docs/tr/transparency.md)

Security engineers: please check it, and tell us through [SECURITY.md](../SECURITY.md).
