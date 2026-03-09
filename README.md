# College Predictor Android App

This is an Android application designed to help students predict college admissions based on various criteria. The app uses **Firebase Authentication** for user registration and login.

## Firebase Setup Instructions

To get the Firebase features working correctly, follow these steps:

### 1. Create a Firebase Project
1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Click **Add project** and follow the setup wizard.
3. Once the project is created, click the **Android icon** to add an app to your project.

### 2. Register Your App
1. In the "Register app" section, enter the Android package name: `com.example.collegepredictor`.
2. Click **Register app**.

### 3. Add Firebase Configuration File
1. Download the `google-services.json` file.
2. Place it in the `app/` directory of this project (already included in this repository, but you should replace it with your own if you want to use your own Firebase project).

### 4. Enable Authentication
1. In the Firebase Console, go to **Build > Authentication**.
2. Click **Get Started**.
3. Under the **Sign-in method** tab, click **Email/Password**.
4. Enable the **Email/Password** switch and click **Save**.

### 5. Setup for Google Sign-in (Optional)
If you plan to add Google Sign-in later, you will need to add your SHA-1 fingerprint:
1. Run `./gradlew signingReport` in your terminal.
2. Copy the SHA-1 fingerprint for the `debug` variant.
3. Go to **Project Settings** in the Firebase Console.
4. Add the SHA-1 fingerprint to your Android app.

## Recent Fixes
- **Internet Permissions**: Added `android.permission.INTERNET` and `android.permission.ACCESS_NETWORK_STATE` to `AndroidManifest.xml`.
- **Firebase Auth Implementation**: Implemented actual sign-up and sign-in logic using `FirebaseAuth` in `Registration.java` and `login.java`.
- **Error Handling**: Added Toast messages to display specific error messages from Firebase (e.g., "Account already exists", "Invalid password").

## How to Build
1. Open the project in **Android Studio**.
2. Wait for Gradle sync to complete.
3. Click **Run** or use `./gradlew assembleDebug`.

## Dependencies
- Firebase Authentication
- AndroidX Material Components
- ConstraintLayout
- Credentials Manager (for future identity features)
