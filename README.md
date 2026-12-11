# My First App

A beginner-friendly native Android app built with **Kotlin** and **Jetpack Compose**.
It runs completely offline and requires no server, database, login, or internet permission.

## Features
- **Title:** `My First App`
- **Subtitle:** `Try the buttons below`
- **Message Card:** Updates smoothly when you tap a button:
  - **Say Hello** → `"Hello! Your app is working."`
  - **Show a Tip** → `"You made this app!"`
  - **Clear** → Clears the message

## How to Run on Your Android Phone (Command Line, No Android Studio)

1. **Prepare Your Android Phone**
   - Open **Settings → About phone** *(on Samsung: **Settings → About phone → Software information**)*.
   - Tap **Build number** **7 times** until you see *"You are now a developer!"*.
   - Go to **Settings → System → Developer options** *(or **Settings → Developer options**)* and turn on **USB debugging**.
   - Connect your phone to your MacBook Air with a **USB-C data cable** and tap **Allow** on *"Allow USB debugging?"*.

2. **Check That Your Mac Sees the Phone**
   ```bash
   ~/Library/Android/sdk/platform-tools/adb devices
   ```
   You should see your device ID followed by `device` (not `unauthorized`).

3. **Build, Install, and Launch the App**
   ```bash
   android run
   ```
   Or install the prebuilt APK directly:
   ```bash
   ~/Library/Android/sdk/platform-tools/adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```

## How to Build a Shareable APK

Run from this project folder:
```bash
./gradlew assembleDebug
```
Your shareable APK will be created at:
```text
app/build/outputs/apk/debug/app-debug.apk
```
You can send `app-debug.apk` to any Android phone (AirDrop, Google Drive, WhatsApp, email, or USB), tap the file on the phone, and allow **"Install unknown apps"** when prompted.
