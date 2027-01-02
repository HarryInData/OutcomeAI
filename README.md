# OutcomeAI Lab V2

Android research companion for retrospective evaluation of manually verified completed outcomes. It uses on-device OCR only during an explicitly started screen session. It does not provide live betting signals, wagering instructions, or future-outcome predictions.

## Requirements

- JDK 17
- Android SDK 35
- Gradle 8.9
- Android device running API 26 or newer

Build a debug APK with:

```bash
gradle :app:assembleDebug
```

GitHub Actions also builds a debug APK artifact.

## First-time setup

1. Open OutcomeAI Lab and choose the single app you intend to inspect.
2. Grant **Usage access** in Android settings. The service uses foreground-app events to pause OCR when the selected app is not active.
3. Optionally grant **Display over other apps** if you want the small session-status panel. OCR does not require this panel.
4. Start a screen session and accept Android's system screen-capture consent prompt. Android requires consent for each new projection session.
5. On Android 13 and newer, allow notifications so the foreground session can show its persistent stop control.

The app does not start capture automatically. Use **Stop screen session** in the app or the Stop action in its notification to end capture. Changing the selected app requires stopping the current session first.

## Review and research

- OCR candidates are suggestions, not verified results. Check them and edit the list before adding outcomes.
- Add only new, completed outcomes, in chronological order (oldest first). Avoid importing the same historical round twice.
- The app stores confirmed numeric outcomes locally in Android preferences. Use **Clear research history** to remove the selected app's locally stored history.
- The reported Brier error compares a sequential model with an expanding historical baseline after a warm-up period. It is a retrospective comparison, not evidence of a reliable future predictive signal.

## Privacy and limitations

- No Internet permission is declared; screenshots are not uploaded to a cloud service.
- Captured frames are processed in memory and are not intentionally saved as image files.
- Usage access and screen-capture access are separate Android permissions/consents.
- OCR can misread values, miss protected windows, or return duplicate candidates. Manually verify all outcomes.
- Stop the session when you are finished. Device testing is required; emulator behaviour and Android vendor restrictions may differ.
