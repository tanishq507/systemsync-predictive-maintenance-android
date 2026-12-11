# SystemSync — Predictive Maintenance

A fresh Android portfolio reconstruction based on the features named in my résumé. It shows machine readings, persists history offline with Room, flags high-risk conditions, and posts an owner notification. It uses Kotlin, MVVM, LiveData, Data Binding, WorkManager, and Dagger 2.

**Scope:** This is a demo with generated sensor readings and a transparent threshold-based health score. The original source code, Arduino hardware integration, and trained ML model were unavailable. This repo does not claim to reproduce the original implementation or validate a production prediction model.

## Open and run

1. Open this folder in Android Studio with Android SDK 35 and JDK 17.
2. Sync Gradle and run the `app` configuration on Android 8.0+.
3. Tap **Add sample reading** to generate one deterministic, rotating sensor sample. The current status and history update from Room.
4. Tap **Check now** to run a WorkManager health check. Periodic checks are scheduled at Android's minimum 15-minute interval; the OS may defer them.
5. On Android 13+, allow notifications to see high-risk alerts.

The project does not commit a generated Gradle wrapper JAR. Android Studio can use its bundled Gradle tooling; generate a wrapper after opening if you need command-line builds.

## Structure

- `data`: Room database and reading repository.
- `domain`: deterministic risk scoring logic.
- `ui`: activity, Data Binding layout, LiveData ViewModel.
- `worker`: periodic checks and notifications.
- `di`: Dagger 2 component and provider module.

The Arduino boundary is a documented CSV-style reading contract (`timestamp`, `temperatureC`, `vibrationMmS`, `currentA`) for a future transport adapter. The demo generates readings locally so it remains runnable without hardware. It was built with the [ECC](https://github.com/affaan-m/ECC) plan, test, implement, and review workflow.
