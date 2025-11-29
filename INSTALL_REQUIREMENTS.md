# Installation Requirements - Deba Loko App

## ✅ What You Need

### 1. Android Studio
**Download & Install:**
- Go to: https://developer.android.com/studio
- Download Android Studio (latest version)
- Run installer
- During setup, install:
  - Android SDK
  - Android SDK Platform
  - Android Virtual Device (AVD)

**Minimum System Requirements:**
- Windows 10/11 (64-bit)
- 8 GB RAM minimum (16 GB recommended)
- 8 GB disk space minimum
- 1280 x 800 minimum screen resolution

### 2. Java Development Kit (JDK)
**Already included with Android Studio!**
- JDK 17 is bundled with Android Studio
- No separate installation needed

### 3. Android SDK
**Automatically installed with Android Studio**
- API Level 23 (Android 6.0) minimum
- API Level 34 (Android 14) recommended

## 🚀 Step-by-Step Installation

### Step 1: Install Android Studio

1. **Download**
   - Visit: https://developer.android.com/studio
   - Click "Download Android Studio"
   - Accept terms and download

2. **Install**
   - Run the installer (.exe file)
   - Choose "Standard" installation
   - Accept all default settings
   - Wait for download of SDK components (may take 15-30 minutes)

3. **First Launch**
   - Open Android Studio
   - Complete the setup wizard
   - Let it download additional components

### Step 2: Open the Project

1. **Launch Android Studio**
2. Click "Open" or "Open an Existing Project"
3. Navigate to the Deba Loko project folder
4. Click "OK"
5. Wait for Gradle sync (first time may take 5-10 minutes)

### Step 3: Configure Android SDK

Android Studio should auto-configure, but if needed:

1. Go to: File → Settings (or Ctrl+Alt+S)
2. Navigate to: Appearance & Behavior → System Settings → Android SDK
3. Ensure these are checked:
   - Android 14.0 (API 34)
   - Android SDK Build-Tools
   - Android SDK Platform-Tools
4. Click "Apply" and "OK"

### Step 4: Set Up Device/Emulator

#### Option A: Physical Device (Recommended)

1. **Enable Developer Options on Phone:**
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times
   - You'll see "You are now a developer!"

2. **Enable USB Debugging:**
   - Go to Settings → Developer Options
   - Turn on "USB Debugging"

3. **Connect to Computer:**
   - Connect phone via USB cable
   - On phone, allow USB debugging when prompted
   - In Android Studio, device should appear in dropdown

#### Option B: Android Emulator

1. **Open Device Manager:**
   - In Android Studio, click phone icon (Device Manager)
   - Or: Tools → Device Manager

2. **Create Virtual Device:**
   - Click "Create Device"
   - Select "Pixel 5" or similar
   - Click "Next"

3. **Download System Image:**
   - Select "Tiramisu" (API 33) or "UpsideDownCake" (API 34)
   - Click "Download" next to the system image
   - Wait for download (may take 10-20 minutes)
   - Click "Next" then "Finish"

### Step 5: Firebase Setup (Optional for Testing)

The project includes a temporary Firebase config for testing. For production:

1. Go to: https://console.firebase.google.com/
2. Click "Add project"
3. Name: "Deba Loko"
4. Follow wizard
5. Add Android app:
   - Package name: `com.debaloko.community`
   - Download `google-services.json`
   - Replace the file in `app/` folder

### Step 6: Build & Run

1. **Sync Gradle:**
   - Click "Sync Project with Gradle Files" (elephant icon)
   - Wait for sync to complete

2. **Select Device:**
   - Use dropdown at top to select your device/emulator

3. **Run:**
   - Click green ▶️ "Run" button
   - Or press Shift+F10
   - Wait for build (first build may take 5-10 minutes)
   - App will launch on device/emulator

## 🔧 Troubleshooting

### "SDK location not found"
**Solution:**
- File → Project Structure → SDK Location
- Set Android SDK location (usually: C:\Users\YourName\AppData\Local\Android\Sdk)

### "Gradle sync failed"
**Solution:**
- File → Invalidate Caches → Restart
- Or: Delete `.gradle` folder and sync again

### "Unable to find bundled Java version"
**Solution:**
- File → Project Structure → SDK Location
- Set JDK location to Android Studio's bundled JDK
- Usually: C:\Program Files\Android\Android Studio\jbr

### "google-services.json missing"
**Solution:**
- A temporary file is already included for testing
- For production, download from Firebase Console

### Build takes too long
**Solution:**
- First build always takes longer (5-10 minutes)
- Subsequent builds are much faster (30 seconds - 2 minutes)
- Ensure good internet connection for dependency downloads

### Emulator won't start
**Solution:**
- Enable virtualization in BIOS (VT-x/AMD-V)
- Or use a physical device instead

## ✅ Verification Checklist

After installation, verify:

- [ ] Android Studio opens without errors
- [ ] Project loads and Gradle syncs successfully
- [ ] Device/emulator appears in dropdown
- [ ] App builds without errors
- [ ] App runs on device/emulator
- [ ] Bottom navigation works
- [ ] Language switching works (More → Settings)

## 📊 Expected Build Times

- **First build:** 5-10 minutes
- **Subsequent builds:** 30 seconds - 2 minutes
- **Clean build:** 2-3 minutes

## 💾 Disk Space Requirements

- Android Studio: ~3 GB
- Android SDK: ~5 GB
- Project dependencies: ~500 MB
- Emulator system image: ~1-2 GB each
- **Total:** ~10-15 GB

## 🌐 Internet Requirements

Required for:
- Downloading Android Studio
- Downloading SDK components
- Downloading Gradle dependencies
- Downloading emulator system images
- Firebase sync (optional)

After initial setup, most development can be done offline.

## 🆘 Getting Help

If you encounter issues:

1. Check Logcat in Android Studio (bottom panel)
2. Read error messages carefully
3. Google the specific error message
4. Check Stack Overflow
5. Review Android Studio documentation

## 🎉 Success!

Once you see the app running with the bottom navigation and can switch languages, you're all set!

**Baga Nagaan Dhuftan!** 🎊
