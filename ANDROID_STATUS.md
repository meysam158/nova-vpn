# Android implementation status

## Implemented
- Native Kotlin and Jetpack Compose Android application.
- Persian RTL-friendly NOVA home screen.
- Official WireGuard Android tunnel library dependency.
- Android VPN service declaration.
- WireGuard profile import through the Android document picker.
- Profile parsing with the official WireGuard Config parser before a profile can be selected.
- Runtime VPN consent flow and GoBackend tunnel start/stop calls.
- Connection UI reflects backend operation results; it does not mark the app connected merely because a file was selected.
- Imported private-key material is parsed in memory and is not written to app files, logs, or this repository.
- GitHub Actions workflow builds and uploads a debug APK.

## Not yet implemented
- Server provisioning, account creation, or a guaranteed free VPN endpoint. The app does not bundle public community configs.
- Persistent encrypted profile storage and multi-profile management.
- Live server directory, latency measurements, traffic statistics, and connection history.
- End-to-end verification on a physical Android device and against a reachable WireGuard server.

## Important
The app can establish a tunnel only when the user imports a valid WireGuard client profile whose peer endpoint is reachable. A valid profile is not itself a VPN server. Do not display sample server locations, fake IP addresses, or fabricated connection metrics as live data.
