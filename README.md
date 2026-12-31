# OutcomeAI Lab V2

Android research companion. Local OCR with explicit screen-capture consent; manually verified completed outcomes and retrospective statistical evaluation. No live betting signals, wagering or cloud screen uploads.

## Build

JDK 17, Android SDK 35, Gradle 8.9: `gradle :app:assembleDebug`. GitHub Actions builds a debug APK artifact.

## Use

Select one app, grant usage access and optional overlay, start a consent-based screen session, switch to the selected app. Review only new completed rounds, oldest first. OCR can misread values or duplicates; protected windows may be unreadable. No Internet permission. Captures are processed in memory; only numeric candidates and confirmed rounds persist. Stop using the notification. The model reports historical Brier error versus an expanding baseline, not future betting signals. Device testing required.

## Troubleshooting

- **The session pauses immediately:** confirm that the selected app is in the foreground and that OutcomeAI has usage-access permission. The service intentionally pauses when another app is active or the device is locked.
- **The overlay is missing:** grant display-over-other-apps permission if you want the optional overlay. The overlay is not required for local capture or review.
- **No candidates appear:** check that the selected app is showing readable, unprotected text. OCR may not recognize stylized, low-contrast, or protected content; try a clearer screen and review candidates manually.
- **A candidate is incorrect or duplicated:** treat OCR output as unverified. Confirm completed rounds in the app before including them in evaluation; do not interpret candidates as outcomes or signals.
- **Stop the session:** use the Stop action in the persistent OutcomeAI notification. Android may also end a screen-capture session when its system permission is revoked.

## Privacy and research boundaries

Screen capture requires explicit Android consent and is restricted to the selected foreground app. Processing is local; the app does not upload screen frames. Numeric OCR candidates are provisional and must not be confused with manually verified completed rounds. The retrospective model is an evaluation tool, not a prediction or wagering recommendation.
