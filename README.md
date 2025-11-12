# Quizzy – Jetpack Compose Quiz App

Quizzy is a modern Android Quiz Application built with Kotlin and Jetpack Compose using MVVM architecture with Hilt Dependency Injection and Retrofit for networking.

## Features

- Modern UI with Jetpack Compose and smooth animations
- Real-time progress with auto-advancing questions
- Online quiz fetching questions from remote API using Retrofit
- Responsive design adapting to different screen sizes
- Reactive architecture with StateFlow for real-time UI updates
- Clean MVVM architecture with proper separation of concerns
- Dependency Injection using Hilt

## Architecture

The app follows MVVM architecture with clean layers:

- **Data Layer**: Retrofit API, Repository implementations, DTO models
- **Domain Layer**: Business models, repository interfaces
- **UI Layer**: Jetpack Compose screens, ViewModels with StateFlow

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM, Clean Architecture
- **Dependency Injection**: Hilt
- **Networking**: Retrofit, OkHttp, Moshi
- **Async Operations**: Kotlin Coroutines, Flow
- **Navigation**: Jetpack Navigation Compose

