# Rules for coding agents

- Never use the Android emulator. Test on a real phone connected with `adb`.
- Leave the phone's settings as they are; never enter or ask for its PIN.
- Build the app with `./scripts/build_apk.sh`.
- Do not commit Windows images, Windows programs, or build artifacts.
- Keep UI changes in `app/`; engine changes require device testing.
