# Install indiTV

indiTV is an Android app. It changes the home screen only. The TV's own settings stay as they are.

| Your TV | Path |
|---|---|
| TCL / iFFALCON 2021 or newer, Sony Bravia, Hisense, Xiaomi / Redmi with Google TV, and other Android TV 9–14 sets | [Google TV / Android TV](#google-tv-and-android-tv) |
| Amazon Fire TV | [Fire TV](#fire-tv) |
| Samsung, LG, Panasonic, or a TV that isn't smart | [Not Android](#not-android) |

To check: Settings > System (or Device Preferences) > About. "Android TV OS" or "Google TV" means the first path.

## Google TV and Android TV

You need the TV remote for a few minutes. The **Google TV** app on a phone can be the remote: sign in with the TV's Google account, tap Remote, and enter the code the TV shows.

1. **Turn on Developer options.** Settings > System > About, then press OK on **Android TV OS build** seven times.
2. **Install Downloader** (by AFTVnews) from the Play Store on the TV.
3. **Let Downloader install apps.** Settings > Apps > Security & restrictions > Unknown sources > **Downloader**. Some TCL models put this under Settings > Privacy > Security & restrictions.
4. **Download indiTV.** In Downloader, open:

   ```
   github.com/abhieq31/indiTV/releases/latest/download/inditv.apk
   ```

   Press Go, then Install, then Open.
5. **Set up indiTV.** Turn each item on with OK:
   - **Home button**: choose Fix. Turn on **Network debugging** (or **Wireless debugging**) in Developer options, then unlock. When the TV asks *Allow USB debugging?*, tick **Always allow** and choose Allow. Debugging can be turned off afterwards.
   - **Continue watching**, **Weather** and **Recent apps**: choose Allow.
   - **Install updates**: you confirm each update.
   - **Keep the Home button on**: so a cleaner app can't switch it off.
6. **Press Home.** indiTV opens. Darshan is the screensaver. To choose how soon it starts: Settings > System > Ambient mode (or Screen saver) > When to start.
7. **Once, on the TV:** Settings > Channels & Inputs > Inputs. Rename the set-top box's HDMI port if you want, and turn on **HDMI-CEC** (TCL calls it **T-Link**) so one remote can do power and volume.

**From a computer instead.** After step 1, turn on Network debugging and note the TV's IP address (Settings > Network).

```sh
# platform-tools: https://developer.android.com/tools/releases/platform-tools
adb connect 192.168.1.50:5555
curl -LO https://github.com/abhieq31/indiTV/releases/latest/download/inditv.apk
sh setup.sh 192.168.1.50 inditv.apk
```

The TV asks once to allow the computer. The script installs indiTV and grants the items in step 5.

**Back to the TV's own home screen:** indiTV Settings > System > **Uninstall indiTV**.

## Fire TV

Install **Downloader** from the Amazon Appstore. Turn on Settings > My Fire TV > Developer options > **Install unknown apps** > Downloader. Download the same address as above.

indiTV runs as an app. Fire OS keeps the Home button, so open indiTV from your apps. The automatic aarti and news may not start over other apps; the row on Home still works.

## Not Android

Samsung, LG and Panasonic TVs can't install Android apps. A streaming stick in a free HDMI port (Google TV Streamer, Chromecast with Google TV, Fire TV Stick, Mi TV Stick) can run indiTV. Follow the path for that stick.

## What the app asks for

The same permissions as Haven: an accessibility service for the Home button, the TV's Continue watching rows, rough location for the weather, usage access for Recent, and installing its own updates. Alarms for the automatic times need no permission. There are no ads and no accounts. The weather lookup, optional daily photos and the update check are the network calls.
