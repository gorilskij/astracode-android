# Astracode for Android

An Android app that scans [Astracode](https://github.com/gorilskij/astracode) codes with the
camera and shows what they hold: text, read with
[astracode-text](https://github.com/gorilskij/astracode-text), or else the bytes or bits.

- `android/`: the app
- `rust/astracode-android/`: its native library, on the `astracode` and `astracode-text`
  crates at released tags

## Build and install

You need JDK 17 or newer, the Android SDK with the NDK, and Rust with the Android target.
Point `ANDROID_HOME` at the SDK, plug in a phone with USB debugging on, then:

```sh
rustup target add aarch64-linux-android
cd android && ./gradlew installDebug
```

That builds the native library for the phone (`android/build-rust.sh`), builds the app
around it and installs it. For the APK alone, run `./gradlew assembleDebug` and look in
`app/build/outputs/apk/debug/`.

The app came from the astracode repository, with its history.
