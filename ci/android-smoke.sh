#!/usr/bin/env bash
set -euo pipefail
adb wait-for-device
adb logcat -c
adb install collection.apk | tee /tmp/collection-install.txt
grep -q Success /tmp/collection-install.txt
adb shell am start -W -n uz.elmir.collection.personal/uz.elmir.collection.MainActivity | tee /tmp/collection-start.txt
grep -q 'Status: ok' /tmp/collection-start.txt
for n in $(seq 1 40); do
  if adb logcat -d -s CollectionLaunch:I | grep -q HOME_READY; then
    adb shell uiautomator dump /sdcard/window.xml >/dev/null || true
    adb shell cat /sdcard/window.xml || true
    echo 'PASS: actual APK installed and home interface rendered on Android'
    exit 0
  fi
  sleep 1
done
adb logcat -d -s CollectionLaunch CollectionWeb AndroidRuntime chromium
exit 1
