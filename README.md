# ExpressiveDesk Launcher

**Run Windows 11 ARM64 programs on Android without a virtual machine.**

ExpressiveDesk Launcher is a modified PocketNT-based Android launcher. It uses PocketNT's user-mode NT kernel to load Windows programs and Microsoft's own DLLs into ordinary Android processes.

## Features

- Windows 11 ARM64 program launcher
- Official Windows image setup and file picker
- Touch, keyboard, mouse, display, and clipboard integration
- PocketNT 0.6.3 engine updates (hardware video decode, game mouse, Open with, battery beside clock, Electron/taskbar repairs), including graphics, game, program, and audio improvements
- Persistent FPS overlay for the whole Windows desktop
- On-screen virtual Xbox gamepad and keyboard improvements

## Requirements

- Android 10 or later on an ARM64 device
- About 14 GB of free storage
- A Windows 11 license

## Build

Requirements: Android NDK, SDK build tools, CMake, Ninja, Zig, llvm-mingw for the full drivers, and a JDK.

The **APK** GitHub Actions workflow performs this build and uploads the result as the `ExpressiveDesk-debug` artifact.

```bash
./scripts/build_apk.sh
```

The APK is written to `build-apk/PocketNT.apk`.

For a release build:

```bash
POCKETNT_RELEASE=1 ./scripts/build_apk.sh
scripts/sign_apk.sh /path/to/keystore.jks
```

## Project layout

- `app/` Android application and UI
- `kernel/`, `driver/`, `shell/`, `setup/` PocketNT engine
- `scripts/` build and test scripts
- `docs/` documentation

## License

GPL-3.0 with additional terms for the name and icon. See `LICENSE` and `ADDITIONAL-TERMS.md`. Based on PocketNT; Windows and the programs you run have their own licenses.
