## SimLinkX for Linux 1.0.3 · x86-64

Your phone's calls and texts, on your computer

The SIM stays in the Android phone. Answer calls with the computer's microphone and speakers, and write texts on a real keyboard.

Needs: 64-bit Linux with PulseAudio or PipeWire, and SimLinkX 1.0.13 or later on the Android phone.

Public preview. Version 1.0.3 was installed over 1.0.2 on Ubuntu 24.04 x86-64. With 1.0.2, MJPEG camera preview, camera pairing and simulated calls passed with an Android emulator, and virtual echo reduction was measured. Physical camera and live call audio still need testing.

<p align="center"><a href="https://github.com/SimLinkX/SimLinkX-App/releases/download/linux-1.0.3/simlinkx_1.0.3_amd64.deb"><img src="../images/buttons/linux-deb-en.svg" width="190" alt="Linux DEB: Ubuntu and Debian"></a> <a href="https://github.com/SimLinkX/SimLinkX-App/releases/download/linux-1.0.3/simlinkx-1.0.3-1.x86_64.rpm"><img src="../images/buttons/linux-rpm-en.svg" width="190" alt="Linux RPM: Fedora"></a> <a href="https://github.com/SimLinkX/SimLinkX-App/releases/download/linux-1.0.3/SimLinkX-1.0.3-linux-x86_64.tar.gz"><img src="../images/buttons/linux-tar-en.svg" width="190" alt="Linux TAR.GZ: Archive download"></a><br><a href="https://github.com/SimLinkX/SimLinkX-App/releases/download/linux-1.0.3/SHA256SUMS-1.0.3-x86_64.txt"><img src="../images/buttons/linux-sums-en.svg" width="190" alt="SHA-256: Verify downloads"></a></p>

Installation guide

`sudo apt install ./simlinkx_1.0.3_amd64.deb`

`sudo dnf install ./simlinkx-1.0.3-1.x86_64.rpm`

`tar -xzf SimLinkX-1.0.3-linux-x86_64.tar.gz && cd SimLinkX-1.0.3-linux-x86_64 && ./install.sh`

Connect: both on one Wi-Fi, tap Pair on the phone, hold the code up to the camera or paste a screenshot of it.

What the computer keeps is encrypted; the key is in your system's keyring. A system without a keyring keeps it in a file only your user can read.

On GNOME there is no icon beside the clock. SimLinkX keeps running when the window is closed; open or quit it from the app menu.

For a new version, download it again and install it over this one.

Version 1.0.3 reads sharp pictures of the pairing code more reliably and shows a card of the maker at the end of Settings. Physical camera and live call audio still need testing. Report problems from Settings in the app.
