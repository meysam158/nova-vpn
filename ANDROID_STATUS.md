# Android implementation status

## Added in this milestone
- Native Android Gradle project using Kotlin and Jetpack Compose.
- Dark NOVA starter screen with Persian UI.
- Free-only product policy reflected in the app.
- A file picker entry point for selecting a WireGuard profile.
- GitHub Actions workflow to compile and upload a debug APK.

## Deliberate safety limitation
The connect button remains disabled. Selecting a configuration file does not establish a VPN tunnel. A real WireGuard backend, secure configuration parsing/import, tunnel lifecycle handling, and end-to-end testing are still required. Do not claim the app is connected until the Android VPN backend confirms a live tunnel.

## Next engineering milestone
Integrate and validate the official WireGuard Android tunnel backend, then implement secure profile import and connection state. Keep private keys only in app-private storage; never log them or commit them to Git.
