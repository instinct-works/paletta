# Paletta (بالتة)

One sticker pack, made on your phone, for WhatsApp, Telegram and Signal.

Pick pictures from your gallery, frame each one, name the pack, and add it to WhatsApp or Telegram in a tap. For Signal the app prepares the whole pack as a folder of files plus the exact steps, because Signal has no upload from the phone.

- Photos stay on your phone. No server, no account, no sign-in.
- Animated stickers from your own videos, encoded to WhatsApp's animated WebP.
- Ten languages: Arabic, English, Spanish and more on the way.
- Two themes, light and dark, plus the phone's own colours on Android 12 and up.

## Install

1. Open the latest release and download the `.apk`.
2. Android asks whether to allow installing from this app the first time. Allow it.
3. Open Paletta, pick your pictures, name the pack, then add it to WhatsApp or Telegram.
4. To update, download the next release and install it over the old one. Your packs and settings stay.

Requires Android 8 or newer. Every build is signed with the same key, so updates install over each other.

## Signal

Signal only accepts a sticker pack made by the Signal Sticker Pack Creator on a computer, with Signal Desktop linked to your phone. The app therefore prepares the pack completely, at Signal's own sizes, and gives you the steps. It never signs in as you, and it never asks for your Signal account.

## Build from source

The app is plain Java and builds without Gradle:

```
aapt2 compile / link, then javac, then d8, then zipalign and apksigner
```

`build.sh` in the source folder does exactly that against `android.jar` and build-tools 34.

## Licence

GNU General Public License v3.0 or later. See LICENSE.
