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
