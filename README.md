# Trismart Android App

A hyperlocal telecommunication mobile app for Batangas Province, Philippines.
Prepared by: Tristan Jude M. Cabasis

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| UI Framework | Jetpack Compose + Material 3 |
| Architecture | MVVM + Clean Architecture |
| DI | Hilt |
| Database | Room |
| Networking | Retrofit + OkHttp |
| Real-time | WebSocket (planned) |
| Auth | Firebase Authentication (OTP) |
| Push Notifications | Firebase Cloud Messaging |
| Image Loading | Coil |

## Project Structure

```
com.trismart.app
├── authentication/       # Login, OTP, ProfileSetup screens + AuthViewModel
├── community/            # Community feed & posts
├── data/
│   ├── models/           # Room entities & data classes
│   └── repository/       # DAOs, Database, Converters
├── di/                   # Hilt dependency injection modules
├── messaging/            # Chats screen & chat list
├── network/              # Retrofit API service
├── notifications/        # FCM service & notifications screen
├── profile/              # Profile screen
├── ui/
│   ├── navigation/       # NavGraph & Screen routes
│   ├── screens/          # MainScreen (bottom nav), FriendsScreen
│   └── theme/            # Color, Type, Theme
├── MainActivity.kt
└── TrismartApp.kt
```

## Setup Instructions

### Step 1: Open in Android Studio
1. Unzip the project
2. Open **Android Studio** (Hedgehog or newer)
3. Click **File → Open** and select the `trismart` folder
4. Wait for Gradle sync to complete

### Step 2: Set up Firebase
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project named `trismart-app`
3. Add an Android app with package name `com.trismart.app`
4. Download `google-services.json` and replace the placeholder in `app/google-services.json`
5. Enable **Phone Authentication** in Firebase Auth
6. Enable **Cloud Messaging** for push notifications

### Step 3: Configure Backend URL
In `app/src/main/java/com/trismart/app/di/AppModule.kt`:
```kotlin
.baseUrl("https://api.trismart.app/v1/")  // Replace with your Spring Boot server URL
```

### Step 4: Run the App
- Connect an Android device or start an emulator (API 26+)
- Click **Run ▶** in Android Studio

## Features Implemented

- ✅ Login screen with phone number input
- ✅ OTP verification screen with countdown timer
- ✅ Profile setup screen (name, username, avatar)
- ✅ Bottom navigation (Chats, Friends, Community, Alerts, Profile)
- ✅ Chat list with online indicators and unread badges
- ✅ Friends screen with friend requests and suggestions
- ✅ Community feed with post types (Announcements, Alerts, Subsidy, Lost & Found)
- ✅ Notifications screen with unread indicators
- ✅ Profile screen with telecom menu items
- ✅ Room database with all entities and DAOs
- ✅ Retrofit API service interface
- ✅ Hilt dependency injection
- ✅ Firebase Cloud Messaging service
- ✅ Blue & White Material 3 theme with dark mode support

## Next Steps (To Implement)

- [ ] Real-time chat screen with WebSocket
- [ ] Firebase OTP integration (replace stub)
- [ ] JWT token interceptor in OkHttp
- [ ] Spring Boot backend
- [ ] GCash/Maya payment integration
- [ ] Google Maps for business listings
- [ ] Data donation feature
- [ ] Subsidy checker (DICT API)

## Notes for Seatwork/Proposal

This project is based on the Trismart Mobile App Proposal targeting Batangas Province.
The package structure follows Clean Architecture with MVVM pattern as proposed.
All dependencies use stable, production-ready versions as of 2024.
