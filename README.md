# MetaVerseDB — Comics Verse Character Explorer

## Project Overview

MetaVerseDB is an Android application that allows users to explore comic-book characters, view character information, save favourites, and organise characters into custom squads.

The application combines data retrieved from an external character API with Firebase Cloud Firestore and a local Room database to provide an interactive character exploration experience.

## Features

- **Character Explorer:** Browse a gallery of comic-book characters retrieved from an external API.
- **Character Search:** Search for characters by name.
- **Character Profiles:** View character portraits, biographies, appearance details, power ratings, and related information.
- **Favourites Collection:** Save and manage favourite characters.
- **Squad Builder:** Create custom squads and add characters to them.
- **Team Details:** View squad information and its character roster.
- **Cloud and Local Data:** Use Firebase Cloud Firestore and Room database for data storage and access.

## Technologies Used

- **Programming Language:** Kotlin
- **User Interface:** Jetpack Compose
- **Architecture:** Model-View-ViewModel (MVVM)
- **Networking:** Retrofit
- **JSON Parsing:** Gson
- **Cloud Database:** Firebase Cloud Firestore
- **Local Database:** Room
- **Asynchronous Programming:** Kotlin Coroutines and StateFlow
- **Navigation:** Jetpack Compose Navigation

## Application Architecture

The application follows the MVVM architecture, separating the user interface, application logic, and data operations.

- **UI Layer:** Jetpack Compose screens and reusable UI components.
- **ViewModel Layer:** Manages screen state and communicates with repositories.
- **Repository Layer:** Coordinates data operations between the API, Firestore, and Room.
- **Data Layer:** Contains data models, API services, database entities, and data access objects.

## Data Management

### External API
Retrofit is used to retrieve comic-book character information from an external API. Gson converts the JSON responses into Kotlin data models.

### Firebase Cloud Firestore
Firestore provides cloud-based storage for application data, including saved characters and squads.

### Room Database
Room provides local database storage for favourites and squads, supporting local data access and persistence.

## Getting Started

### Prerequisites

- Android Studio
- Android SDK
- A compatible Android emulator or physical Android device
- A Firebase project configured for the application

### Installation

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle to synchronise the project.
4. Register the Android application in your Firebase project using the package name com.sanaya.metaversedb.
5. Download the Firebase configuration file (google-services.json) and place it in the app module.
6. Ensure Cloud Firestore is configured for the Firebase project. 
7. Build and run the application on an emulator or Android device.

**Note:** Do not commit API secrets, private keys, or sensitive Firebase configuration credentials to a public repository.

## Project Structure

The application follows a modular package structure within `com.sanaya.metaversedb`.

- **database:** Room database configuration and type converters.
- **firebase:** Firebase authentication and Firestore management.
- **model:** Character data models, entities, and supporting data classes.
- **navigation:** Application screen navigation.
- **remote:** Retrofit API service and network configuration.
- **repository:** Data access objects, repositories, character mapping, and data synchronisation.
- **testing:** Testing-related components.
- **ui/components:** Reusable Jetpack Compose components.
- **ui/screens:** Application screens, including Explorer, Character Profile, Collection, Team Builder, Team Details, and Create Team.
- **viewmodel:** Contains ExplorerViewModel and its factory for managing character data and screen state.
- **ui/theme:** Application colour palette, theme configuration, and typography.

## Author

Android Final Project — MetaVerseDB  
Comics Verse Character Explorer
