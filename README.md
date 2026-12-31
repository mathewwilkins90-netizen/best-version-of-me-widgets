# Best Version of Me – Android companion

This is an initial native Android wrapper for the supplied 2027 web dashboard, with four Glance home-screen widgets. The widgets currently open the app and show static prompts; they do not yet read or write the dashboard's browser localStorage. Data synchronisation and live widget updates are a later integration step.

## Build

Run `gradle assembleDebug` with JDK 17 and Android SDK 35 installed. The GitHub Actions workflow in `.github/workflows/android.yml` builds the debug APK and publishes it as an artifact.
