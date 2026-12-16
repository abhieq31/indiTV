# indiTV

A home screen for an Indian Google TV or Android TV: one row for this part of the day, the Gujarati tithi under the clock, and **Darshan** — drifting devotional paintings — when the set is resting.

The stock launcher doesn't know a family's morning, the sandhya aarti, or the news on the set-top box. indiTV does, and it stays out of the way while something else is on.

![Home screen on the night wallpaper: Home and Tata Play, the clock and tithi, and the evening row](docs/home.jpg)

## Install

Google TV and Android TV. Download [inditv.apk](https://github.com/abhieq31/indiTV/releases/latest/download/inditv.apk) ([all releases](https://github.com/abhieq31/indiTV/releases)).

**On the TV.** Install **Downloader**, allow it to install apps, and open:

```
github.com/abhieq31/indiTV/releases/latest/download/inditv.apk
```

Open indiTV and follow **Set up**, then press Home.

**From a computer**, with the TV's network debugging on:

```sh
adb connect 192.168.1.50:5555
adb install -r inditv.apk
sh setup.sh 192.168.1.50 inditv.apk
```

`setup.sh` installs the APK if you pass it, and grants the Home button, the screensaver and the other permissions only adb can grant. Menu paths for TCL and the other sets are in [docs/install.md](docs/install.md).

Times, videos and the greeting live in [`src/tv/inditv/home/Family.java`](src/tv/inditv/home/Family.java).

## Limitations

- Android only. Samsung, LG and other non-Android sets can't install it. On Fire TV the app runs, and Amazon keeps the Home button.
- The sunrise Chalisa, the sunset aarti and the 8:30 PM switch to HDMI 1 run only while indiTV itself is on screen. They never turn the TV on, and they don't interrupt another app.
- The tithi is the one at sunrise for the city in `Family.java`. A tithi that changes within minutes of sunrise can be a day off a printed panchang.
- The Home button uses an accessibility service. If indiTV crashes three times within three minutes, it stops taking Home for half an hour so the TV's own home screen still works.
- Tried on a TCL 55" Android TV 9. The code also handles Android 8 and Google TV on Android 10–14.

## Build

JDK 17 and an Android SDK with `platforms;android-34`. `ANDROID_HOME` must point at the SDK.

```sh
./gradlew test
./gradlew assembleDebug
```

`sh build.sh` signs a release APK with `inditv.keystore` (created the first time; keep it, or updates won't install). GitHub Actions runs the tests and a debug build on every push and pull request. A signed release is published from `main` when the repository secrets `KEYSTORE_B64` and `KS_PASS` are set.

## Licence

MIT ([LICENSE](LICENSE)), with Haven's copyright kept. Wallpapers, the Inter font and the Projectivy plugin interface are in [NOTICE.md](NOTICE.md). indiTV is a fork of [Haven](https://github.com/joydeepsjce/haven-tv). It isn't affiliated with Google, TCL, Tata Play, YouTube or any streaming service.
