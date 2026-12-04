#!/bin/sh
# Builds a debug-grade signed APK of BURN with the Android SDK command-line tools (no Gradle).
# Needs: JDK, Android build-tools 35 + platform android-35, and YOUR OWN keystore.
# Usage: ANDROID_SDK=/path/to/sdk KEYSTORE=/path/to/your.jks KS_PASS=... ./build.sh
set -e
: "${ANDROID_SDK:?set ANDROID_SDK}" "${KEYSTORE:?set KEYSTORE}" "${KS_PASS:?set KS_PASS}"
cd "$(dirname "$0")"
B=$ANDROID_SDK/build-tools/35.0.0; P=$ANDROID_SDK/platforms/android-35/android.jar
rm -rf out gen assets; mkdir -p out gen assets; cp ../index.html assets/index.html
"$B/aapt2" compile --dir res -o res.zip
"$B/aapt2" link -o base.apk -I "$P" --manifest AndroidManifest.xml -A assets --java gen res.zip
javac --release 8 -d out -cp "$P" src/app/burn/local/M.java gen/app/burn/local/R.java
"$B/d8" --lib "$P" --min-api 26 --output . out/app/burn/local/*.class
cp base.apk u.apk; zip -q -j u.apk classes.dex
"$B/zipalign" -f 4 u.apk a.apk
"$B/apksigner" sign --ks "$KEYSTORE" --ks-pass env:KS_PASS --out BURN.apk a.apk
rm -f u.apk a.apk base.apk res.zip
echo built BURN.apk
