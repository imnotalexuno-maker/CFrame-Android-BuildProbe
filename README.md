# CFrame-Android-BuildProbe

Standalone proof of Rust + JNI + Kotlin + Gradle + Android NDK packaging for Android ARM64. It is separate from ForgeSDK and CFrame Engine.

## Architecture

Kotlin `MainActivity` loads `libbuildprobe.so` and calls the exported JNI symbol. Rust is compiled as a `cdylib` for `aarch64-linux-android`; Gradle packages it under `lib/arm64-v8a`.

## Requirements

For local builds: JDK 17, Android SDK platform 36, Build Tools 36.0.0, NDK 28.2.13676358, Rust stable with target `aarch64-linux-android`, and cargo-ndk 4.1.2. Gradle 9.6.0 is pinned by the Wrapper and AGP 9.4.0 is configured.

## Build

Build the Rust library from `native/`:

```sh
cargo install cargo-ndk --version 4.1.2 --locked
cd native
cargo ndk --target aarch64-linux-android --platform 23 --output-dir ../app/src/main/jniLibs build --release
cd ..
./gradlew assembleDebug
```

## JNI

The native export is `Java_com_cframe_buildprobe_MainActivity_rustMessage`. The Activity loads the library and displays the Rust string. CI packaging checks do not prove runtime device behavior; install and launch on ARM64 Android to validate JNI execution.

## GitHub Actions and APK download

Pushes to `main` run `.github/workflows/android-build.yml`; it also supports manual dispatch. The job builds the ARM64 native library and Debug APK, validates APK presence, ABI library entry, signature, alignment and SHA-256, then uploads the APK and reports. Download the APK from the workflow run's **Artifacts** section.
