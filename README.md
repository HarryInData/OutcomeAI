# OutcomeAI Lab V2

Android research companion. Local OCR with explicit screen-capture consent; manually verified completed outcomes and retrospective statistical evaluation. No live betting signals, wagering or cloud screen uploads.

## Build

JDK 17, Android SDK 35, Gradle 8.9:

```sh
gradle :app:assembleDebug
```

GitHub Actions builds a debug APK artifact.

## Use

1. Select one app to monitor.
2. Grant usage access; the floating panel permission is optional.
3. Start a screen session and approve Android's screen-capture prompt.
4. Switch to the selected app. OCR pauses when another app is foreground.
5. Review detected values and keep only new, completed rounds, oldest first.
6. Stop the session using the in-app control or the persistent notification.

OCR can misread values or duplicates; protected windows may be unreadable. Treat every detected value as an unverified candidate until you confirm it manually.

## Local data and privacy

- The app has no Internet permission and does not upload screen content.
- Screen frames are processed in memory; screenshots are not saved.
- Numeric history is stored locally in Android app preferences, separately for each selected app.
- The current OCR candidate text, selected app label/package and monitoring status are also stored locally.
- **Clear research history** deletes the saved numeric history for the currently selected app only. It does not clear OCR candidate text or histories belonging to other selected apps.
- To remove all app-local preferences and history, use Android Settings → Apps → OutcomeAI Lab → Storage → Clear storage, or uninstall the app. This also resets the selected app and monitoring status.
- Usage access and overlay permissions can be revoked in Android Settings. Stop an active screen session before revoking access.

Only numeric candidates and confirmed rounds persist; screen frames remain in memory. Stop using the notification if the session should end immediately.

## Research interpretation

The model reports historical Brier error versus an expanding baseline. Lower Brier error is better, but retrospective performance does not establish a future predictive signal. Results are descriptive research metrics, not future betting signals or wagering instructions. Device testing is required.
