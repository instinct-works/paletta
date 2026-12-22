#!/usr/bin/env python3
"""Walk the app on the emulator and screenshot each thing he asked for tonight.

Welcome, home in light, the pack with pictures, the keep-or-remove question,
the emoji picker with its packs, Appearance with the icon row second, an icon
swap, the emoji style tap staying put, and home in dark.
"""
import json
import re
import struct
import subprocess
import time
import zlib

PKG = "com.instinct.balatta"


def sh(cmd, capture=False):
    print("+", cmd, flush=True)
    p = subprocess.run(cmd, shell=True, capture_output=True, text=True)
    if p.stdout:
        print(p.stdout[:3000], flush=True)
    if p.stderr:
        print("ERR:", p.stderr[:1500], flush=True)
    return p.stdout if capture else ""


def shot(name):
    sh("adb exec-out screencap -p > %s" % name)


def dump():
    sh("adb shell uiautomator dump /sdcard/ui.xml > /dev/null 2>&1")
    return sh("adb shell cat /sdcard/ui.xml", capture=True)


def center(xml, text):
    m = re.search(r'text="%s"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"' % re.escape(text), xml)
    if not m:
        return None
    return (int(m.group(1)) + int(m.group(3))) // 2, (int(m.group(2)) + int(m.group(4))) // 2


def tap(x, y, wait=2):
    sh("adb shell input tap %d %d" % (x, y))
    time.sleep(wait)


def tap_text(xml, labels, wait=3):
    if isinstance(labels, str):
        labels = [labels]
    for label in labels:
        c = center(xml, label)
        if c:
            print("tapping %s at %s" % (label, c), flush=True)
            tap(c[0], c[1], wait)
            return label
    print("not on screen:", labels, flush=True)
    return None


def write_png(path, rgb, size=512):
    raw = b"".join(b"\x00" + bytes(rgb) * size for _ in range(size))

    def chunk(tag, data):
        body = tag + data
        return struct.pack(">I", len(data)) + body + struct.pack(">I", zlib.crc32(body) & 0xffffffff)

    header = struct.pack(">IIBBBBB", size, size, 8, 2, 0, 0, 0)
    with open(path, "wb") as fh:
        fh.write(b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", header)
                 + chunk(b"IDAT", zlib.compress(raw, 6)) + chunk(b"IEND", b""))


def seed_pack():
    """Real 512px WebP stickers and a tray, decoded from the committed fixtures.

    The app checks every sticker is valid WebP before it lets a pack be confirmed,
    so plain test pictures are refused and the confirmed state can never be reached.
    """
    import base64
    import os
    with open(os.path.join("tools", "fixtures", "pack_fixtures.json")) as fh:
        fixtures = json.load(fh)
    for name, blob in fixtures.items():
        with open(name, "wb") as fh:
            fh.write(base64.b64decode(blob))
    # the pack needs a name and an author: with empty ones «أكد الحزمة» only opens
    # «الحزمة فيها حاجة ناقصة», and the confirmed state and «فك الحزمة» are never reached
    with open("pack.json", "w") as fh:
        json.dump({"title": "ستيكرز الشلة", "author": "عمر", "tray": "tray.png",
                   "stickers": ["s1.webp", "s2.webp", "s3.webp"]}, fh, ensure_ascii=False)
    base = "/data/data/%s/files" % PKG
    sh("adb shell mkdir -p %s/pack" % base)
    for name in ("s1.webp", "s2.webp", "s3.webp", "tray.png", "pack.json"):
        sh("adb push %s %s/pack/%s" % (name, base, name))
    uid = ""
    listing = sh("adb shell pm list packages -U %s" % PKG, capture=True)
    if "uid:" in listing:
        uid = listing.split("uid:")[1].split()[0].strip()
    if uid:
        sh("adb shell chown -R %s:%s %s/pack" % (uid, uid, base))
    else:
        print("NO-UID: could not read the app user id", flush=True)
    sh("adb shell chmod 771 %s/pack" % base)
    sh("adb shell chmod 660 %s/pack/*" % base)
    sh("adb shell restorecon -R %s/pack" % base)
    print("SEED:", sh("adb shell ls -lZ %s/pack" % base, capture=True).replace("\n", " | "), flush=True)


def on_home(xml):
    """The home screen is up when the first card's title is in the tree and the language
    list is not. The welcome screen photographs like a home screen at a glance, which cost
    us three worthless captures, so this is checked rather than assumed."""
    if "اختار لغتك" in xml or "يلا نبدأ" in xml:
        return False
    return "اختر صورك" in xml or "اختر" in xml


def wait_home(seconds=30):
    """Wait for the home screen, tapping the start button once if the first run screen
    is still there, and fail the capture loudly if it never arrives."""
    for attempt in range(2):
        for _ in range(seconds):
            xml = dump()
            if on_home(xml):
                return True
            time.sleep(1)
        tap_text(dump(), "يلا نبدأ", wait=5)
    return False


def main():
    sh("adb root", capture=True)
    time.sleep(3)
    sh("adb wait-for-device")
    sh("adb install -r paletta.apk")
    sh("adb shell wm size 1080x2340")
    sh("adb shell wm density 440")

    # 4 — the first open: the mark, the name and the language list
    sh("adb shell pm clear %s" % PKG)
    sh("adb shell cmd uimode night no")
    sh("adb shell am start -n %s/.MainActivity" % PKG)
    time.sleep(7)
    shot("01-welcome-light.png")
    xml = dump()
    if not tap_text(xml, "يلا نبدأ", wait=4):
        sh("adb shell input swipe 540 1800 540 900 400")
        time.sleep(2)
        tap_text(dump(), "يلا نبدأ", wait=5)
    xml = dump()
    if "اختار لغتك" in xml:
        print("STILL-ON-WELCOME: the start button did not take", flush=True)
        sh("adb shell input swipe 540 1800 540 900 400")
        time.sleep(2)
        tap_text(dump(), "يلا نبدأ", wait=5)
    shot("02-home-light.png")

    # 3 — pictures in the strip, then the keep-or-remove question on the little cross
    seed_pack()
    sh("adb shell am force-stop %s" % PKG)
    sh("adb shell am start -n %s/.MainActivity" % PKG)
    time.sleep(6)
    shot("03-home-with-pictures.png")
    xml = dump()
    print("STRIP:", re.findall(r'text="[^"]*صور[^"]*"', xml)[:3], flush=True)
    if not tap_text(xml, "\u2715", wait=3):
        print("NO-CROSS: the seeded pictures are not in the strip", flush=True)
    else:
        shot("04-keep-or-remove.png")
        tap_text(dump(), "سيبها", wait=2)

    sh("adb shell input swipe 540 1500 540 700 400")
    time.sleep(2)
    sh("adb shell input swipe 540 1500 540 700 400")
    time.sleep(2)
    shot("12-home-bottom.png")

    # the share card: the three marks and the Signal row, which is the last thing he scrolls to
    sh("adb shell input swipe 540 800 540 1600 400")
    time.sleep(1)
    sh("adb shell input swipe 540 800 540 1600 400")
    time.sleep(2)
    shot("13-share-card.png")

    # the confirmed state: the chip and the button that replaces «أكد الحزمة».
    # the page is scrolled to the share card by now, so come back to a fresh home screen and
    # walk up to the button instead of typing anything: typing only opens the soft keyboard,
    # and the keyboard sits over the button.
    sh("adb shell am force-stop %s" % PKG)
    sh("adb shell am start -n %s/.MainActivity" % PKG)
    time.sleep(5)
    sh("adb logcat -c")
    tapped = False
    for _ in range(6):
        xml = dump()
        c = center(xml, "أكد الحزمة")
        if c and 200 < c[1] < 2100:
            tap(c[0], c[1], 3)
            tapped = True
            break
        sh("adb shell input swipe 540 1500 540 1000 300")
        time.sleep(2)
    time.sleep(3)
    # say plainly why a confirm did not take, instead of silently writing a screenshot of a dialog
    xml = dump()
    if "الحزمة فيها حاجة ناقصة" in xml:
        print("PACK-PROBLEMS:", re.findall(r'text="([^"]*)"', xml)[:14], flush=True)
        tap_text(xml, "تمام", wait=2)
    shot("14-pack-confirmed.png")
    # the phone's own error log for the tap: a crash here looks exactly like nothing happening
    raw = sh("adb logcat -d -t 800", capture=True)
    keep = [l for l in raw.splitlines()
            if "AndroidRuntime" in l or "instinct.balatta" in l or "FATAL" in l]
    open("crash-log.txt", "w").write("\n".join(keep[-140:]) or "no log lines for the app")
    print("CRASHLOG:", len(keep), flush=True)
    print("CONFIRMED:", tapped,
          re.findall(r'text="[^"]*(?:متأكدة|فك الحزمة)[^"]*"', dump())[:4], flush=True)

    # and back: «فك الحزمة» takes the pack out of the confirmed state, pictures untouched
    xml = dump()
    if tap_text(xml, "فك الحزمة", wait=4):
        time.sleep(2)
        shot("15-pack-unconfirmed.png")
        print("UNCONFIRMED:", re.findall(r'text="[^"]*(?:متأكدة|فك الحزمة|أكد الحزمة)[^"]*"',
                                         dump())[:4], flush=True)

    # 2 — the picker as its own screen, then one of its named packs
    sh("adb shell am start -n %s/.EmojiPickerActivity" % PKG)
    time.sleep(5)
    shot("05-emoji-picker.png")
    tap_text(dump(), ["وشوش وناس", "طبيعة"], wait=3)
    shot("06-emoji-pack.png")
    sh("adb shell am force-stop %s" % PKG)

    # 5 — Appearance, the icon row second, then a real swap
    sh("adb shell am start -n %s/.AppearanceActivity" % PKG)
    time.sleep(5)
    shot("07-appearance.png")
    before = sh("adb shell cmd package resolve-activity --brief -c android.intent.category.LAUNCHER %s" % PKG, capture=True)
    if tap_text(dump(), ["قطة", "زنبق", "شمس", "ليل"], wait=6):
        shot("08-appearance-icon-swapped.png")
    after = sh("adb shell cmd package resolve-activity --brief -c android.intent.category.LAUNCHER %s" % PKG, capture=True)

    # 6 — scroll down to the emoji style and tap it: the page must stay where it is
    for _ in range(3):
        sh("adb shell input swipe 540 1500 540 700 400")
        time.sleep(1)
    shot("09-appearance-scrolled.png")
    if tap_text(dump(), ["قديم", "عادي"], wait=3):
        shot("10-emoji-style-after-tap.png")

    # 7 — Settings has to read as clearly as the home screen, in both modes
    sh("adb shell cmd uimode night no")
    sh("adb shell am force-stop %s" % PKG)
    sh("adb shell am start -n %s/.SettingsActivity" % PKG)
    time.sleep(5)
    shot("16-settings-light.png")
    sh("adb shell am force-stop %s" % PKG)
    sh("adb shell cmd uimode night yes")
    sh("adb shell am start -n %s/.SettingsActivity" % PKG)
    time.sleep(5)
    shot("17-settings-dark.png")

    # the glass style: tapping one must leave the page where it is
    sh("adb shell am force-stop %s" % PKG)
    sh("adb shell am start -n %s/.AppearanceActivity" % PKG)
    time.sleep(5)
    for _ in range(3):
        sh("adb shell input swipe 540 1500 540 900 400")
        time.sleep(1)
    shot("18-glass-before.png")
    if tap_text(dump(), ["مجمّد", "ملوّن", "دخاني"], wait=3):
        shot("19-glass-after-tap.png")

    # the painting turned off: the page must still look like the app
    # the toggle lives at the top of the page, and the glass checks above left it
    # scrolled down to the glass styles, so start the page fresh before looking for it
    sh("adb shell am force-stop %s" % PKG)
    sh("adb shell am start -n %s/.AppearanceActivity" % PKG)
    time.sleep(5)
    xml = dump()
    if tap_text(xml, "أزرار زجاجية فوق الخلفية", wait=3):
        sh("adb shell am force-stop %s" % PKG)
        sh("adb shell am start -n %s/.MainActivity" % PKG)
        time.sleep(6)
        shot("20-home-no-glass.png")
        # put the glass back before the dark capture, or 11 photographs the no-glass page
        # instead of the dark home. Start the page fresh: the toggle sits at the top, and
        # looking for it after a scroll is what missed it the first time.
        sh("adb shell am force-stop %s" % PKG)
        sh("adb shell am start -n %s/.AppearanceActivity" % PKG)
        time.sleep(5)
        tap_text(dump(), "أزرار زجاجية فوق الخلفية", wait=3)
        xml = dump()
        if re.search(r'text="أزرار زجاجية فوق الخلفية"[^>]*checked="false"', xml):
            print("GLASS-RESTORE: still off, tapping once more", flush=True)
            tap_text(xml, "أزرار زجاجية فوق الخلفية", wait=3)
        sh("adb shell am force-stop %s" % PKG)

    # 8 — the same screens in the dark
    sh("adb shell cmd uimode night yes")
    sh("adb shell am force-stop %s" % PKG)
    sh("adb shell am start -n %s/.MainActivity" % PKG)
    time.sleep(7)
    if not wait_home():
        print("FAIL-NOT-HOME: the dark capture is not the home screen; refusing to write it",
              flush=True)
        raise SystemExit(1)
    shot("11-home-dark.png")

    for name, text in (("aliases-before.txt", before), ("aliases-after.txt", after)):
        with open(name, "w") as fh:
            fh.write(text)
    for name in ("IconMain", "IconSunflower", "IconCat", "IconLily", "IconStarry"):
        for label, text in (("before", before), ("after", after)):
            m = re.search(name + r"[\s\S]{0,400}?enabled=(true|false)", text)
            print("ALIAS %s %s: %s" % (name, label, m.group(1) if m else "?"), flush=True)


if __name__ == "__main__":
    main()
