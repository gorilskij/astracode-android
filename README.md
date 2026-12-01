# Astracode app

The application around [Astracode](https://github.com/gorilskij/astracode) (codes from bits
and back) and [Astraencode](https://github.com/gorilskij/astraencode) (text to bits and
back): what a code's payload means is decided here.

- `android/`: the Android app, a camera scanner and generator
- `rust/astracode-android/`: the scanner as a native library for the app, on the
  `astracode` crate at a released tag

## Build and install the Android app

You need JDK 17 or newer, the Android SDK with the NDK, and Rust with the Android target.
Point `ANDROID_HOME` at the SDK, plug in a phone with USB debugging on, then:

```sh
rustup target add aarch64-linux-android
cd android && ./gradlew installDebug
```

That builds the Rust scanner for the phone (`android/build-rust.sh`), builds the app
around it and installs it. For the APK alone, run `./gradlew assembleDebug` and look in
`app/build/outputs/apk/debug/`.

The app and its library were moved here from the astracode repository, with their history.
