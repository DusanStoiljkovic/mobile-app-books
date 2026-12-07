# Bookpedia

A Kotlin Multiplatform app (Android and iOS) for searching books and keeping a personal reading list.

> Work in progress.

## Tech stack

- Kotlin Multiplatform, Compose Multiplatform (Material 3)
- Coroutines and Flow, MVVM

## Project structure

- `shared` – shared code and UI for all platforms (`commonMain`, plus platform-specific source sets)
- `androidApp` – Android entry point
- `iosApp` – iOS entry point (Xcode project)

## Running the app

- Android: run the `androidApp` configuration in Android Studio, or `./gradlew :androidApp:assembleDebug`
- iOS: open `iosApp/iosApp.xcodeproj` in Xcode and run
