# Deba Loko App - Setup Guide

## Prerequisites
- Android Studio (latest version)
- JDK 17 or higher
- Firebase account

## Firebase Setup

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project named "Deba Loko"
3. Add an Android app with package name: `com.debaloko.community`
4. Download `google-services.json` and place it in `app/` directory
5. Enable Firestore Database
6. Enable Firebase Cloud Messaging

## Firestore Collections Structure

### news
```
{
  title: string
  content: string
  category: string
  timestamp: number
  imageUrl: string (optional)
  language: string (om/am)
}
```

### service_requests
```
{
  type: string
  description: string
  location: string
  status: string
  timestamp: number
}
```

### events
```
{
  title: string
  description: string
  location: string
  eventDate: number
  category: string
  language: string
}
```

### directory
```
{
  name: string
  type: string
  address: string
  phone: string
  description: string
  language: string
}
```

## Build & Run

1. Open project in Android Studio
2. Sync Gradle files
3. Connect Android device or start emulator
4. Click Run

## Testing Offline Mode

1. Run app with internet
2. Let data sync
3. Turn off internet
4. App should still display cached data

## Next Steps

- Add drawable icons for bottom navigation
- Implement RecyclerView adapters
- Add image loading library (Coil/Glide)
- Set up Firebase security rules
- Add user authentication (optional)
- Implement search functionality
- Add language switcher
