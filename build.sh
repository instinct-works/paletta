#!/bin/bash
# Build Paletta's APK without Gradle: aapt2 -> javac -> d8 -> zipalign -> apksigner.
# Needs build-tools 34.0.0, platform android-34 and a JDK 17 on PATH.
# Signing comes from the environment, so no key or password lives in the repo:
#   PALETTA_KEYSTORE   path to the release keystore (default: ../paletta-release.jks)
#   PALETTA_STORE_PASS keystore and key password
#   PALETTA_ALIAS      key alias (default: paletta)
set -e
cd "$(dirname "$0")"

VERSION_CODE="${VERSION_CODE:-28}"
VERSION_NAME="${VERSION_NAME:-1.27}"
OUT="${OUT:-$PWD/paletta-$VERSION_NAME.apk}"
KS="${PALETTA_KEYSTORE:-../paletta-release.jks}"
KS_PASS="${PALETTA_STORE_PASS:-}"
ALIAS="${PALETTA_ALIAS:-paletta}"

SDK="${ANDROID_SDK:-$HOME/Android/Sdk}"
BT="$SDK/build-tools/34.0.0"
JAR="$SDK/platforms/android-34/android.jar"

rm -rf build
mkdir -p build/gen build/classes build/dex

"$BT/aapt2" compile --dir res -o build/res.zip
"$BT/aapt2" link -o build/base.apk -I "$JAR" --manifest AndroidManifest.xml \
  -A assets \
  --java build/gen --min-sdk-version 23 --target-sdk-version 34 \
  --version-code "$VERSION_CODE" --version-name "$VERSION_NAME" build/res.zip

javac -encoding UTF-8 -nowarn -source 11 -target 11 -classpath "$JAR" -d build/classes \
  $(find src build/gen -name '*.java')

"$BT/d8" --lib "$JAR" --min-api 23 --output build/dex $(find build/classes -name '*.class')

cd build
cp base.apk unsigned.apk
zip -q -j unsigned.apk dex/classes.dex
"$BT/zipalign" -p -f 4 unsigned.apk aligned.apk
if [ -z "$KS_PASS" ]; then
  # staging: everything up to the signature, so the only missing input is the key password
  cp aligned.apk "$OUT"
  echo "UNSIGNED $OUT  (no PALETTA_STORE_PASS set, so nothing was signed)"
  "$BT/aapt2" dump badging "$OUT" | head -3
  exit 0
fi
"$BT/apksigner" sign --ks "$KS" --ks-pass "pass:$KS_PASS" --key-pass "pass:$KS_PASS" \
  --ks-key-alias "$ALIAS" --out "$OUT" aligned.apk
"$BT/apksigner" verify --print-certs "$OUT" | head -5
"$BT/aapt2" dump badging "$OUT" | head -12
