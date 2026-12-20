<div align="center">

<img src="app/src/main/zahma-playstore.png" alt="Za7ma app icon" width="140">

# Za7ma

**Know before you go: an Android app that shows how crowded your favorite places are, in real time.**

[![Android](https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white)](https://developer.android.com/)
[![Java](https://img.shields.io/badge/Java-11-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Firebase](https://img.shields.io/badge/Firebase-Realtime_Database-FFCA28?logo=firebase&logoColor=black)](https://firebase.google.com/products/realtime-database)
[![Gradle](https://img.shields.io/badge/Gradle-Kotlin_DSL-02303A?logo=gradle&logoColor=white)](https://gradle.org/)

</div>

## Overview

*Za7ma* (زحمة) means "crowd". The app helps you avoid waiting in line: it shows how many people are in each place right now, whether it's open, and lets you keep the places you visit often as favorites.

People counts are stored in a **Firebase Realtime Database**, so any change, for example from a sensor counting the devices nearby, appears on every phone instantly.

## Features

- **Live crowd levels** for each place, updated as soon as the database changes
- **Open or closed status** based on each place's opening hours
- **Favorites**, saved on the phone in SQLite, with their own screen
- **Directions** that open the place in Google Maps
- **Sharing** a place's details with friends through any app
- **Side menu** with Home, Favorites and an About page

The app currently follows three places: Dakar, Chaneb and Switch.

## Architecture

```mermaid
flowchart LR
    counter([People counter]) -->|people count| fb[(Firebase<br/>Realtime Database)]
    fb -->|live updates| app[Za7ma Android app]
    app <--> fav[(SQLite<br/>favorites)]
    app --> maps[Google Maps]
    app --> share[Share sheet]
```

## Project structure

```text
app/src/main/
├── java/com/example/projet/
│   ├── MainActivity.java           # Places, live counts, opening hours, maps and sharing
│   ├── FavoritesActivity.java      # Saved places
│   ├── InfosActivity.java          # About page
│   ├── BaseActivity.java           # Shared side menu
│   ├── FirebaseManager.java        # Realtime Database access
│   ├── FavoriteDatabaseHelper.java # SQLite storage for favorites
│   └── PlaceOccupancy.java         # Place model
└── res/                            # Layouts, icons and colors
```

## Getting started

You need [Android Studio](https://developer.android.com/studio) and a Firebase project.

1. Clone the repository and open it in Android Studio:

   ```bash
   git clone https://github.com/kader-555/za7ma.git
   ```

2. In the [Firebase console](https://console.firebase.google.com/), add an Android app with the package name `com.example.projet` and create a Realtime Database.
3. Download `google-services.json` and place it in the `app/` folder. It's ignored by Git, so it stays private.
4. Run the app on a phone or an emulator with Android 7.0 or newer.

To see the counts change, edit the values for `dakar`, `chenab` and `switch` at the root of your database.

## Current limitations

- **Fixed places:** the three places and their opening hours are written in the code.
- **About page:** the social links and WhatsApp number are placeholders.
- **No screenshots yet:** they'll be added once the app is running against a Firebase project again.

## Author

**Mouhamed Abdelkader** · [@kader-555](https://github.com/kader-555)
