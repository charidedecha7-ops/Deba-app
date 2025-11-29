# Deba Loko Community App

Android application for community services in Deba Loko, Seba Boru Woreda, Gujii, Oromia.

## 🌍 Multilingual Support
- 🟢 **Afaan Oromoo** (Primary)
- 🔴 **አማርኛ Amharic** (Secondary)
- 🔵 **English** (International)

## ✨ Features
- 📰 Local News & Announcements
- 📁 Community Directory (Schools, Health Centers, Government Offices)
- 🛠️ Public Service Requests (Water, Roads, Health Emergencies)
- 📅 Event Calendar (Markets, Cultural Events, Community Meetings)
- 🎭 Cultural & Educational Resources
- 📴 Offline Support
- 🔔 Push Notifications

## 🚀 Quick Start

### 1. Prerequisites
- Android Studio (latest version)
- JDK 17 or higher
- Android device or emulator (API 23+)

### 2. Setup Firebase
1. Go to https://console.firebase.google.com/
2. Create project: "Deba Loko"
3. Add Android app with package: `com.debaloko.community`
4. Download `google-services.json`
5. Place in `app/` folder

### 3. Run
```bash
# Open in Android Studio
File → Open → Select project folder

# Sync Gradle
Click "Sync Now" or Ctrl+Shift+O

# Run on device/emulator
Click ▶️ Run button or Shift+F10
```

## 📱 Screenshots
[Add screenshots here after running the app]

## 🏗️ Tech Stack
- **Language**: Kotlin
- **Architecture**: MVVM + Repository Pattern
- **Database**: Room (SQLite) for offline, Firebase Firestore for cloud
- **Notifications**: Firebase Cloud Messaging
- **UI**: Material Design 3, ViewBinding
- **Async**: Kotlin Coroutines + LiveData

## 📂 Project Structure
```
app/src/main/
├── java/com/debaloko/community/
│   ├── data/
│   │   ├── local/          # Room DAOs & Database
│   │   ├── model/          # Data models
│   │   └── repository/     # Repository layer
│   ├── service/            # Firebase messaging
│   ├── ui/
│   │   ├── fragments/      # UI fragments
│   │   └── viewmodel/      # ViewModels
│   └── utils/              # Utilities
└── res/
    ├── layout/             # XML layouts
    ├── values/             # Strings (Afaan Oromoo)
    ├── values-am/          # Strings (Amharic)
    └── values-en/          # Strings (English)
```

## 📖 Documentation
- [Quick Start Guide](QUICK_START.md)
- [Detailed Setup](HOW_TO_RUN.md)
- [Setup Guide](SETUP_GUIDE.md)
- [Multilingual Guide](MULTILINGUAL_GUIDE.md)
- [Implementation Guide (Afaan Oromoo)](IMPLEMENTATION_GUIDE_OM.md)

## 🔧 Configuration

### Firebase Collections
Create these collections in Firestore:
- `news` - Local news and announcements
- `events` - Community events
- `directory` - Community directory entries
- `service_requests` - Public service requests
- `feedback` - User feedback
- `cultural_resources` - Cultural and educational content

### Firestore Security Rules (Development)
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /{document=**} {
      allow read, write: if true; // Change for production!
    }
  }
}
```

## 🧪 Testing
1. Run app on device/emulator
2. Test language switching: More → Settings → Language
3. Test offline mode: Disable internet
4. Add test data to Firebase Firestore
5. Test push notifications from Firebase Console

## 📦 Building APK

### Debug APK
```
Build → Build Bundle(s) / APK(s) → Build APK(s)
```

### Release APK
```
Build → Generate Signed Bundle / APK
```

## 🌐 Minimum Requirements
- Android 6.0 (API 23) or higher
- Internet connection for initial sync
- ~50 MB storage

## 🤝 Contributing
This is a community project for Deba Loko residents. Contributions welcome!

## 📄 License
[Add your license here]

## 📞 Contact
- Email: support@debaloko.et
- Phone: +251-xxx-xxx-xxx

## 🙏 Acknowledgments
Built for the community of Deba Loko, Seba Boru Woreda, Gujii Zone, Oromia Region.

---

**Baga Nagaan Dhuftan!** | **እንኳን ደህና መጡ!** | **Welcome!**
