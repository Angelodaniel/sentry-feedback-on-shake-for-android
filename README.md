# Android Shake Example with Sentry

A sample Android app demonstrating shake gesture detection to trigger Sentry User Feedback.

## Features

- 🤳 Shake device to trigger feedback modal
- 📊 Sentry Performance Monitoring (100% sample rate)
- 🎥 Sentry Session Replay
- 📝 Comprehensive breadcrumb logging
- 💬 User Feedback collection

## Setup

### Prerequisites

- Android Studio
- Android SDK
- A Sentry account ([sign up for free](https://sentry.io/signup/))

### Configuration

1. Clone this repository
2. Create a `local.properties` file in the root directory (or copy from `local.properties.example`):

```properties
sdk.dir=/path/to/your/Android/sdk

# Get your DSN from https://sentry.io/settings/projects/<your-project>/keys/
SENTRY_DSN=https://your-sentry-dsn-here@sentry.io/your-project-id
```

3. Get your Sentry DSN:
   - Go to [Sentry.io](https://sentry.io)
   - Create a new Android project (or use an existing one)
   - Navigate to **Settings → Projects → [Your Project] → Client Keys (DSN)**
   - Copy the DSN and add it to `local.properties`

4. Sync the project with Gradle files
5. Build and run the app

## Usage

### Testing on Emulator

To trigger the shake gesture on an Android emulator:

**Option 1: Keyboard Shortcut**
- Press `Cmd + M` (Mac) or `Ctrl + M` (Windows/Linux)

**Option 2: ADB Command**
```bash
adb shell input keyevent 82
```

**Option 3: Extended Controls**
1. Click the "More" button (⋯) in the emulator toolbar
2. Select "Virtual sensors"
3. Manually adjust accelerometer values rapidly

### Testing on Physical Device

Simply shake your physical device to trigger the feedback modal.

## Sentry Configuration

The app is configured with:

- **Performance Monitoring**: 100% transaction sample rate
- **Session Replay**: 100% session and error sample rate
- **Breadcrumbs**: User interactions, lifecycle events, network requests, system events

These can be adjusted in `MyApplication.kt`.

## Security

This project uses `local.properties` to store the Sentry DSN, which is gitignored to prevent accidentally committing sensitive credentials. Never commit your `local.properties` file or any file containing your actual DSN.

## License

This is a demonstration project for educational purposes.
