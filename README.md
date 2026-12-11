# SystemSync - Predictive Maintenance

An Android app for monitoring machine health from sensor readings. It displays the latest status, keeps a local history, checks readings in the background, and alerts the owner when the demo health score is high.

## Features

- **Machine health dashboard**
  - View temperature, vibration, current, and a health status
  - Add sample readings to see the dashboard update
- **Offline history**
  - Store readings locally with Room
  - Show recent readings through LiveData and Data Binding
- **Background health checks**
  - Run an immediate check or schedule periodic checks with WorkManager
  - Post a notification when the latest reading has a high risk score
- **MVVM architecture**
  - Keep UI, data access, and scoring logic in separate packages
  - Use Dagger 2 for dependency injection

## Tech Stack

Kotlin, Android Jetpack, MVVM, LiveData, Room, Data Binding, WorkManager, and Dagger 2.

## Setup Instructions

1. Clone the repository:

   ```bash
   git clone https://github.com/tanishq507/systemsync-predictive-maintenance-android.git
   ```

2. Open the project folder in Android Studio with Android SDK 35 and JDK 17.
3. Sync Gradle and run the `app` configuration on an Android 8.0 or newer device or emulator.
4. Tap **Add sample reading** to populate the dashboard and history.
5. Tap **Check now** to run a background health check. On Android 13 or newer, allow notifications to see high-risk alerts.

Periodic WorkManager checks use Android's minimum 15-minute interval, and the OS may defer them. The repository does not include a generated Gradle wrapper JAR; Android Studio can use its bundled tooling.

## Testing

Run `HealthScoreTest` from Android Studio, or run `:app:testDebugUnitTest` with Gradle after syncing the project. The test checks healthy and high-risk readings.

## Code Organization

- `data/`: Room entity, DAO, and database
- `domain/`: health scoring logic
- `ui/`: activity and LiveData ViewModel
- `worker/`: background checks and notifications
- `di/`: Dagger 2 component and module

## Notes

This is a new version built without the original source code. It uses simulated readings and a threshold-based score. Arduino integration and a trained machine-learning model are not included, so the score should not be treated as a validated prediction.
