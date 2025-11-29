# How to Run Deba Loko App

## Prerequisites

### 1. Install Android Studio
- Download from: https://developer.android.com/studio
- Install Android Studio (latest version recommended)
- During installation, include Android SDK and Android Virtual Device

### 2. Install Java Development Kit (JDK)
- JDK 17 or higher required
- Android Studio usually includes this

## Setup Steps

### Step 1: Open Project in Android Studio

1. Launch Android Studio
2. Click "Open" or "Open an Existing Project"
3. Navigate to the project folder (where this file is located)
4. Click "OK"
5. Wait for Gradle sync to complete (may take a few minutes)

### Step 2: Firebase Setup (Required)

1. Go to https://console.firebase.google.com/
2. Click "Add project" or use existing project
3. Enter project name: "Deba Loko"
4. Follow the setup wizard
5. Add an Android app:
   - Package name: `com.debaloko.community`
   - App nickname: Deba Loko
   - Click "Register app"
6. Download `google-services.json`
7. Place it in the `app/` folder (same level as build.gradle.kts)

### Step 3: Enable Firebase Services

In Firebase Console:

1. **Firestore Database**
   - Go to Build → Firestore Database
   - Click "Create database"
   - Start in test mode (for development)
   - Choose location closest to Ethiopia

2. **Cloud Messaging**
   - Go to Build → Cloud Messaging
   - Already enabled by default

### Step 4: Sync Gradle

1. In Android Studio, click "Sync Project with Gradle Files" (elephant icon)
2. Wait for sync to complete
3. Fix any errors if they appear

### Step 5: Run the App

#### Option A: Run on Physical Device (Recommended)

1. Enable Developer Options on your Android phone:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times
   - Go back to Settings → Developer Options
   - Enable "USB Debugging"

2. Connect phone to computer via USB
3. Allow USB debugging on phone
4. In Android Studio, select your device from dropdown
5. Click the green "Run" button (▶️) or press Shift+F10

#### Option B: Run on Emulator

1. In Android Studio, click "Device Manager" (phone icon)
2. Click "Create Device"
3. Select a phone (e.g., Pixel 5)
4. Download a system image (API 30 or higher recommended)
5. Click "Finish"
6. Select the emulator from dropdown
7. Click the green "Run" button (▶️)

## First Run

When the app launches for the first time:

1. You'll see the News screen (empty initially)
2. Navigate using bottom navigation
3. Go to More → Settings to change language
4. Test offline mode by turning off internet

## Testing Features

### Add Test Data to Firebase

Go to Firestore Console and add sample documents:

#### Collection: `news`
```json
{
  "title": "Baga Nagaan Dhuftan",
  "content": "Appii Deba Loko irratti baga nagaan dhuftan!",
  "category": "beeksisa",
  "timestamp": 1700000000000,
  "language": "om"
}
```

#### Collection: `events`
```json
{
  "title": "Gabaa Deba Loko",
  "description": "Gabaan guyyaa Wiixata",
  "location": "Deba Loko",
  "eventDate": 1735000000000,
  "category": "market",
  "language": "om"
}
```

#### Collection: `directory`
```json
{
  "name": "Mana Barumsaa Deba Loko",
  "type": "school",
  "address": "Deba Loko, Seba Boru",
  "phone": "+251-xxx-xxx-xxx",
  "language": "om"
}
```

## Troubleshooting

### Gradle Sync Failed
- Check internet connection
- File → Invalidate Caches → Restart
- Update Gradle version in gradle-wrapper.properties

### google-services.json Missing
- Download from Firebase Console
- Place in `app/` folder (not `app/src/`)
- Sync Gradle again

### App Crashes on Launch
- Check Logcat in Android Studio
- Ensure Firebase is properly configured
- Check minimum SDK version (API 23+)

### No Data Showing
- Add test data to Firestore
- Check internet connection
- Check Firestore security rules (should allow read/write in test mode)

## Building APK for Distribution

### Debug APK (for testing)
```
Build → Build Bundle(s) / APK(s) → Build APK(s)
```
APK location: `app/build/outputs/apk/debug/app-debug.apk`

### Release APK (for production)
```
Build → Generate Signed Bundle / APK
```
Follow the wizard to create keystore and sign APK

## Minimum Requirements

- **Android Version**: 6.0 (API 23) or higher
- **Internet**: Required for initial sync, optional afterwards
- **Storage**: ~50 MB
- **RAM**: 2 GB minimum

## Support

For issues or questions:
- Check Logcat for error messages
- Review Firebase Console for backend issues
- Ensure all dependencies are properly synced

Happy coding! 🚀
