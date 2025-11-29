# Build Instructions - Deba Loko App

## Quick Build Commands

### Using Android Studio (Recommended)

1. **Open Project**
   ```
   File → Open → Select project folder
   ```

2. **Sync Gradle**
   ```
   Click "Sync Project with Gradle Files" icon
   Or: File → Sync Project with Gradle Files
   ```

3. **Build**
   ```
   Build → Make Project
   Or: Ctrl+F9
   ```

4. **Run**
   ```
   Run → Run 'app'
   Or: Shift+F10
   Or: Click green ▶️ button
   ```

### Using Command Line (Windows)

```powershell
# Navigate to project directory
cd path\to\DebaLokoApp

# Build debug APK
.\gradlew.bat assembleDebug

# Install on connected device
.\gradlew.bat installDebug

# Build and install
.\gradlew.bat installDebug
```

## Build Variants

### Debug Build (for testing)
```
Build → Build Bundle(s) / APK(s) → Build APK(s)
```
Output: `app/build/outputs/apk/debug/app-debug.apk`

### Release Build (for production)
```
Build → Generate Signed Bundle / APK
```
Requires keystore for signing.

## Build Configuration

### Current Settings
- **Minimum SDK:** API 23 (Android 6.0)
- **Target SDK:** API 34 (Android 14)
- **Compile SDK:** API 34
- **Build Tools:** Latest
- **Kotlin:** 1.9.20
- **Gradle:** 8.2

### Dependencies
All dependencies are automatically downloaded during Gradle sync:
- AndroidX libraries
- Material Design 3
- Room Database
- Firebase SDK
- Kotlin Coroutines

## Build Outputs

After successful build, find outputs in:
```
app/build/outputs/
├── apk/
│   ├── debug/
│   │   └── app-debug.apk
│   └── release/
│       └── app-release.apk
└── bundle/
    └── release/
        └── app-release.aab
```

## Clean Build

If you encounter build issues:

```powershell
# Clean project
.\gradlew.bat clean

# Rebuild
.\gradlew.bat build
```

Or in Android Studio:
```
Build → Clean Project
Build → Rebuild Project
```

## Build Time Estimates

- **First build:** 5-10 minutes (downloads dependencies)
- **Incremental build:** 30 seconds - 2 minutes
- **Clean build:** 2-3 minutes

## Troubleshooting Build Issues

### Issue: "Gradle sync failed"
**Solution:**
```
File → Invalidate Caches → Restart
```

### Issue: "SDK not found"
**Solution:**
Create/update `local.properties`:
```properties
sdk.dir=C\:\\Users\\YourName\\AppData\\Local\\Android\\Sdk
```

### Issue: "google-services.json missing"
**Solution:**
A temporary file is included. For production, download from Firebase Console.

### Issue: "Out of memory"
**Solution:**
Edit `gradle.properties`:
```properties
org.gradle.jvmargs=-Xmx4096m -Dfile.encoding=UTF-8
```

## Verification

After build completes, verify:
- [ ] No errors in Build output
- [ ] APK generated in outputs folder
- [ ] App installs on device
- [ ] App launches without crashes

## Next Steps

After successful build:
1. Install on device/emulator
2. Test all features
3. Test language switching
4. Test offline mode
5. Add real data to Firebase

Happy building! 🚀
