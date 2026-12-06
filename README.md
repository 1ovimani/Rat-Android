# CART3R Device Management (Consent-Based)

A transparent Android device-management starter project for devices enrolled with the owner's informed consent.

## Scope

- Admin and Client Android app foundation
- Firebase Authentication, Firestore, and Cloud Functions enrollment architecture
- Explicit runtime permission prompts and visible user actions
- HackLab Red Neon UI theme
- Android API 26+ baseline (Android 8 through current releases)

## Safety and platform limits

This project does not implement hidden camera/microphone capture, SMS interception, stealth tracking, persistence against user removal, or silent arbitrary APK installation. Location, camera, and microphone features must be foreground, user initiated, and clearly disclosed. Normal Android apps cannot silently install packages or defeat uninstall controls.

## Build

Open this repository in Android Studio, configure Firebase using your own `google-services.json` (do not commit secrets), then build the app. A GitHub Actions workflow will run the Gradle build.

## Status

Starter scaffold; not yet a production-ready MDM. Secure enrollment, Firebase rules, App Check, abuse controls, and testing must be completed before real deployment.
