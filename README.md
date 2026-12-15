# OutcomeAI Lab V2
Android research companion. Local OCR with explicit screen-capture consent; manually verified completed outcomes and retrospective statistical evaluation. No live betting signals, wagering or cloud screen uploads.
## Build
JDK 17, Android SDK 35, Gradle 8.9: gradle :app:assembleDebug. GitHub Actions builds a debug APK artifact.
## Use
Select one app, grant usage access and optional overlay, start a consent-based screen session, switch to the selected app. Review only new completed rounds, oldest first. OCR can misread values or duplicates; protected windows may be unreadable. No Internet permission. Captures are processed in memory; only numeric candidates and confirmed rounds persist. Stop using the notification. The model reports historical Brier error versus an expanding baseline, not future betting signals. Device testing required.
