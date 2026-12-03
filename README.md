# Astracode for Android

Point your phone at an [Astracode](https://github.com/gorilskij/astracode) and read it.

## The app

- Scans live from the camera, with the Rust scanner running on the phone.
- Reads text made with [astracode-text](https://github.com/gorilskij/astracode-text), and
  opens links.
- Anything else shows as bytes or bits.
- Any orientation, mirror images, light on dark, bent surfaces.
- Copy what it read with one tap.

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

## Layout

- `android/`: the app
- `rust/astracode-android/`: its native library, on the `astracode` and `astracode-text`
  crates at released tags
