# Android Common Screens Application (Java + XML)

An Android application built with Java and XML. It started as Assignment 2 (common screens, navigation and input validation) and was extended in Assignment 3 with adapters, a data source, menus, tabs and a navigation drawer.

## Assignment 2 Features
- **Splash Screen:** shows app branding and moves to Login.
- **Login Screen:** email and password fields with validation.
- **Register Screen:** validation for full name, email and matching passwords.
- **Forgot / Reset Password:** simulated password recovery flow.
- **Home Screen:** dashboard of modules.
- **Profile Screen:** user information and Logout.
- **Technical:** LinearLayout, GridLayout and ConstraintLayout, explicit Intents, `strings.xml` and night-mode colors.

## Assignment 3 Features
- **Data source:** internal SQLite database (`DBHelper`, table `modules` with id, title, description and favorite). Six modules are inserted the first time the app runs.
- **Adapter:** custom `RecyclerView.Adapter` (`ModuleAdapter`) with its own ViewHolder and row layout (`item_module.xml`).
- **Options menu:** toolbar menu with Add Module, Refresh, About and Logout.
- **Context menu:** long-press an item to Edit or Delete it.
- **Popup menu:** the three-dot button on each item gives Toggle Favorite and Share.
- **Tab navigation:** TabLayout + ViewPager2 with "All Modules" and "Favorites" tabs.
- **Navigation drawer:** Home, Favorites, Profile, About and Logout.

## Navigation Flow
Splash -> Login -> Home (toolbar menu, tabs and drawer) -> Profile / Logout.
Login also links to Register and Forgot Password -> Reset Password.

## Main Files (Assignment 3)
`HomeActivity`, `ModuleListFragment`, `PagerAdapter`, `ModuleAdapter`, `ModuleDialog`, `DBHelper`, `Module`.

## How to Run
Open the project in Android Studio, let Gradle sync, and run the `app` module on an emulator or device.
# Android Application Development – Assignment 4

## Project Overview

This project focuses on implementing advanced Android application features as part of Assignment 4. It extends the existing Android application by introducing offline data management, cloud synchronization, web service integration, API testing using Postman, and WebView functionality.

The objective is to understand how modern Android applications manage data offline, communicate with external services, synchronize information with cloud databases, and display web content within a mobile application.

## Technologies Used

- Android Studio
- Java
- XML
- SharedPreferences
- SQLite Database
- Firebase Realtime Database
- Web Services / APIs
- Postman
- Android WebView

---

## 1. Offline Support and Cloud Synchronization

Offline support was implemented using internal Android storage mechanisms along with cloud-based synchronization.

### SharedPreferences

- Used for storing lightweight application data in key-value format.
- Allows application preferences and relevant information to remain available locally.

### SQLite Database

- Used for structured local data storage.
- Stores application module information.
- Allows users to access locally saved data without requiring an internet connection.

### Firebase Realtime Database

- Integrated Firebase Realtime Database for cloud-based data storage.
- Implemented a Backup to Cloud feature.
- Retrieves locally stored module records and uploads them to Firebase.
- Stores module information including title, description and favorite status.

### Cloud Backup Process

1. Retrieve module records from the local SQLite database.
2. Prepare the records for cloud synchronization.
3. Upload module information to Firebase Realtime Database.
4. Display a confirmation message after successful backup.

Example confirmation:

`Backed up N items to cloud`

---

## 2. Web Services Implementation and Postman API Testing

Web services were explored and implemented to understand communication between Android applications and external services.

### Implementation

- Integrated web service functionality into the Android application.
- Practiced sending requests to external APIs.
- Worked with API responses and data communication.
- Understood how mobile applications interact with backend services.

### Postman API Testing

Postman was used for API testing and verification.

The testing process included:

- Sending API requests.
- Checking server responses.
- Verifying response data.
- Understanding HTTP status codes.
- Testing API communication independently from the Android application.

This helped develop practical knowledge of REST APIs and client-server communication.

---

## 3. WebView Integration

Android WebView was implemented to display web content directly inside the mobile application.

### Features

- Embedded website content within the Android application.
- Used Android WebView to load web pages.
- Configured internet access permissions.
- Enabled JavaScript support where required by the website.
- Allowed users to browse the integrated website without opening a separate browser application.

### Implementation

The WebView component was integrated into the Android application using Java and XML.

The website is loaded directly inside the application's WebView interface.

---

## Project Objectives Achieved

- Implemented local data storage using Android internal storage.
- Worked with SharedPreferences and SQLite.
- Integrated Firebase Realtime Database for cloud backup.
- Explored web service integration.
- Used Postman for API testing.
- Implemented website integration using Android WebView.
- Gained practical understanding of offline-first mobile application development.

## How to Run the Project

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Configure Firebase using the appropriate `google-services.json` file.
5. Connect an Android device or start an emulator.
6. Run the application.

An internet connection is required for cloud synchronization, external API communication and loading online websites.


