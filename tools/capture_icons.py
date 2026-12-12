#!/usr/bin/env python3
"""Install the app, open Appearance, screenshot the icon row, tap a variant,
then read back which launcher alias is enabled on the device."""
import re
import subprocess
import time

PKG = "com.instinct.balatta"


def run(cmd, capture=False):
    print("+", cmd, flush=True)
    p = subprocess.run(cmd, shell=True, capture_output=True, text=True)
    if p.stdout:
        print(p.stdout[:4000], flush=True)
    if p.stderr:
        print("ERR:", p.stderr[:2000], flush=True)
    return p.stdout if capture else ""


run("adb root", capture=True)
time.sleep(3)
run("adb wait-for-device")
run("adb install -r paletta.apk")
run("adb shell wm size 1080x2340")
run("adb shell wm density 440")
run("adb shell cmd uimode night yes")
run("adb shell am force-stop " + PKG)
run("adb shell am start -n %s/.AppearanceActivity" % PKG)
time.sleep(8)
run("adb exec-out screencap -p > appearance-before.png")
run("adb shell uiautomator dump /sdcard/ui.xml > /dev/null 2>&1")
xml = run("adb shell cat /sdcard/ui.xml", capture=True)

with open("ui-appearance.xml", "w") as fh:
    fh.write(xml)

before = run("adb shell dumpsys package %s" % PKG, capture=True)
with open("dumpsys-before.txt", "w") as fh:
    fh.write(before)

target = None
for label in ("قطة", "شمس", "زنبق", "ليل"):
    m = re.search(r'text="%s"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"' % re.escape(label), xml)
    if m:
        x = (int(m.group(1)) + int(m.group(3))) // 2
        y = (int(m.group(2)) + int(m.group(4))) // 2
        target = (label, x, y)
        break

if target:
    print("tapping %s at %d,%d" % target, flush=True)
    run("adb shell input tap %d %d" % (target[1], target[2]))
else:
    print("no icon label found in the dump", flush=True)

time.sleep(5)
run("adb exec-out screencap -p > appearance-after.png")
after = run("adb shell dumpsys package %s" % PKG, capture=True)
with open("dumpsys-after.txt", "w") as fh:
    fh.write(after)


def enabled(dump):
    out = []
    for name in ("IconMain", "IconSunflower", "IconCat", "IconLily", "IconStarry"):
        m = re.search(name + r"[\s\S]{0,400}?enabled=(true|false)", dump)
        out.append("%s=%s" % (name, m.group(1) if m else "?"))
    return " ".join(out)


print("ALIASES BEFORE:", enabled(before), flush=True)
print("ALIASES AFTER :", enabled(after), flush=True)
