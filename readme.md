# FishyTune

<img src="docs/assets/fishytune-logo.png" alt="FishyTune logo" width="240">

FishyTune is a lightweight Android music player for your local collection, built with Media3 and Material 3. Choose your music folders and browse your library by song, playlist, or folder.

## Install

Official builds are distributed through [GitHub Releases](https://github.com/UnExplainableFish52/FishyTune/releases). The Android package ID is `com.fishydev52.tune`.

To set up your library, open FishyTune, choose a folder in internal storage or on an SD card, and allow Android’s music and audio permission. FishyTune queries Android’s media index for the selected folders and their subfolders. You can add or remove folders from **More options → Music folders**.

## Build from source

Open the project in Android Studio with JDK 21, Android SDK Platform 37.0, NDK 28.2.13676358, and CMake 3.22.1. The pinned Media3 build also uses SDK 35 and several project modules use SDK 36.

```powershell
git submodule update --init --recursive
.\gradlew.bat :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/`. GitHub release builds use the optimized `release` variant and the FishyTune signing key.

## Upstream and license

FishyTune is a fork of [Gramophone](https://github.com/FoedusProgramme/Gramophone) by FoedusProgramme, based on Gramophone 1.1.2. The original work is credited to AkaneTan, nift4, and the Gramophone contributors.

The project is licensed under the GNU General Public License, version 3 or later. See [LICENSE](LICENSE) for the license text.
