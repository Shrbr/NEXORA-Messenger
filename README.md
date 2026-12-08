# NEXORA Messenger — Android starter

Independent NEXORA Android project. It does not use Telegram accounts or Telegram infrastructure.

## Included
- Native Kotlin + Jetpack Compose Android UI prototype
- Persian RTL welcome, login and signup screens
- Initial conversation-list UI
- Supabase SQL starter with row-level security
- GitHub Actions workflow for a debug APK build

## Honest implementation status
The current login/signup buttons only navigate locally. Real Supabase authentication, profile creation, direct/group chat operations, live message delivery, push notifications, media upload and end-to-end encryption are not yet connected. This ZIP is source code, not an installable APK.

Read `SETUP-FA.md` for the exact setup steps and the two public project values needed for integration.

## Build environment
- JDK 17
- Android SDK 35
- Gradle / Android Gradle Plugin as declared in the project

## Identity
- App name: NEXORA
- Application ID: `app.nexora.messenger`
- Developer credit: Shayan Ramezani

Do not publish this prototype as a production messenger before completing backend integration and security testing.
