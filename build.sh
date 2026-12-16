#!/bin/sh
# Builds a signed APK with Gradle. Needs JDK 17+ and an Android SDK (platforms;android-34
# and build-tools). Set ANDROID_HOME, or ANDROID_SDK_ROOT.
#
#   ANDROID_HOME=/path/to/sdk sh build.sh
#
# Optional: KS_PASS, KEYSTORE (default inditv.keystore), TMDB_KEY, DEBUGGABLE=1 for a debug APK.
set -e
cd "$(dirname "$0")"

SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"
[ -n "$SDK" ] && [ -d "$SDK" ] || { echo "Set ANDROID_HOME to your Android SDK folder." >&2; exit 1; }
export ANDROID_HOME="$SDK"

if [ -n "$JAVA_HOME" ]; then
  if command -v cygpath >/dev/null 2>&1; then
    PATH="$(cygpath -u "$JAVA_HOME")/bin:$PATH"
    export JAVA_HOME="$(cygpath -w "$JAVA_HOME")"
  else
    PATH="$JAVA_HOME/bin:$PATH"
  fi
fi

KEYSTORE="${KEYSTORE:-inditv.keystore}"
KS_PASS="${KS_PASS:-inditv-local}"
if [ ! -f "$KEYSTORE" ]; then
  keytool -genkeypair -keystore "$KEYSTORE" -storepass "$KS_PASS" -keypass "$KS_PASS" \
      -alias inditv -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=indiTV" >/dev/null 2>&1
fi

chmod +x ./gradlew
if [ -n "${DEBUGGABLE:-}" ]; then
  exec ./gradlew assembleDebug --stacktrace
fi
exec ./gradlew assembleRelease --stacktrace -Pkeystore="$PWD/$KEYSTORE" -PksPass="$KS_PASS"
