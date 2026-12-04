# BURN

**Spend like the month is a clock.** BURN turns one monthly number into one daily number: what you can burn today. Add a spend in two taps, watch tomorrow's number get fatter or thinner, and see every day as a heat map or as torn-off receipts.

One HTML file. No account. No server. No tracking. Your data lives on your phone and nowhere else.

<p>
<img src="docs/home.png" width="19%"> <img src="docs/add.png" width="19%"> <img src="docs/map.png" width="19%"> <img src="docs/tape.png" width="19%"> <img src="docs/over.png" width="19%">
</p>

*Screenshots are the real app running on made-up data (`examples/BURN-test-month.json`).*

## How it works

1. Set a monthly budget. Add your fixed bills (rent, wifi, gym). BURN sets them aside first.
2. What is left, split over the days remaining, is **LEFT TODAY**.
3. Tap **ADD SPEND**, type an amount, tap a sticker (chai, food, ride, study, fun, shop, other, bills).
4. The big number drops. The **TOMORROW** card says how much fatter or thinner tomorrow gets because of it.
5. Go over, and the screen turns red and tells you so. Underspend, and the surplus rolls into tomorrow.

## Screens

- **BURN (home):** today's number, the clock vs money bars, tomorrow and this month, ADD SPEND and UNDO.
- **MAP:** the month as a heat map, one cell per day (green under, red over). Tap a day for the details, or switch to weekly bars and category totals.
- **TAPE:** every day as a receipt. Arm a line, tap TEAR to delete it, UNDO if it was a mistake. Swipe or use the arrows to move between days.
- **Menu:** monthly budget, bills, category caps, FEEL (haptics, motion, optional sound; sound is off by default) and BACKUP.

## Run it

Open `index.html` in a browser. It is built for a phone-sized screen, so it looks best in a phone browser. Nothing to install or build.

## Install as an Android app (optional)

`android/` wraps the same `index.html` in a bare WebView app (`app.burn.local`). It asks for no permissions except vibration.

You build and sign it yourself. You need a JDK and the Android SDK command-line tools (build-tools 35, platform android-35), plus your own keystore:

```sh
ANDROID_SDK=/path/to/sdk KEYSTORE=/path/to/your.jks KS_PASS=your-password sh android/build.sh
```

The result is `android/BURN.apk`. Install it over an older build only if it was signed with the same keystore and has a higher `versionCode` in `android/AndroidManifest.xml`. No keystore or APK is committed here.

## Privacy

- Everything is stored in your browser's `localStorage` on your device. The app makes no network requests, has no analytics and needs no account.
- Clearing browser data or losing the phone erases it. Back up from **Menu > BACKUP**.
- The Android wrapper is built with `allowBackup=false` and has no internet permission.

## Backup and restore

**Menu > BACKUP > EXPORT TO FILE** saves `BURN-backup-DATE.json`. **RESTORE FROM FILE** reads one back. You get a preview first, and nothing changes until you confirm. You can REPLACE ALL or, if the app already has data, MERGE. Restore has an UNDO.

### Try it with test data

`examples/BURN-test-month.json` is a made-up month in the same format the app exports: 129 spends from 1 Nov to 4 Dec 2026, a ₹10,000 budget, three bills (rent, wifi, gym) and two category caps.

1. Open BURN, go to **Menu > BACKUP > RESTORE FROM FILE**.
2. Pick `examples/BURN-test-month.json`.
3. Confirm. Restoring **replaces** what is in the app, so export your own data first if you have any.

The data is shifted to a fixed date range. The home screen computes "today" from your phone's clock, so for the best look set the date to early December 2026 or just browse the MAP and TAPE history.

## Files

| Path | What |
|---|---|
| `index.html` | The whole app (HTML, CSS, JS and embedded fonts) |
| `android/` | WebView wrapper and build script |
| `examples/BURN-test-month.json` | Made-up test month for restore |
| `docs/` | README screenshots |

## Status and testing

Tested in headless Chrome at phone size: add, undo, map, tape tear, bills, caps, backup and restore, and tap handling after fast swipes. Real-phone feel (haptics, sound timing, pinch zoom) has only been checked by the author on one Android phone. Bug reports are welcome.

Fonts: Anton and Space Mono, both under the SIL Open Font License. This repo has no license file yet, so all rights are reserved by default until one is added.
