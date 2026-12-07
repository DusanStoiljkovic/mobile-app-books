# Bookpedia

A Kotlin Multiplatform app (Android, iOS, Desktop) for searching books and keeping a personal reading list.

> Work in progress.

## Tech stack

- Kotlin Multiplatform, Compose Multiplatform
- Ktor (networking), Room (local database), Koin (dependency injection)
- Coroutines and Flow, MVVM

## Running the app

- Android: `./gradlew :composeApp:assembleDebug`, or run the `composeApp` configuration in Android Studio
- Desktop: `./gradlew :composeApp:run`
- iOS: open `iosApp/iosApp.xcodeproj` in Xcode and run
