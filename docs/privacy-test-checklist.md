# Screen capture privacy regression checklist

Use an Android test device with synthetic text in a test app. Do not use real account details or financial activity. These are manual acceptance tests, not a record of passing tests.

| Scenario | Expected result |
| --- | --- |
| Cancel the Android screen capture consent dialog | No capture session starts. |
| Start a session and switch away from the selected test app | Candidate updates stop and the overlay disappears. |
| Lock the device during a session | Candidate updates stop while locked. |
| Revoke usage access during a session | Foreground detection fails closed; no new candidates are saved. |
| Stop from the foreground notification | Capture ends, the overlay disappears and the notification is removed. |
| Stop screen sharing using Android system controls | The projection callback stops the service. |
| Return to the app after stopping | No capture resumes without a new consent flow. |

## Recording results

Record Android version, device model, app build, scenario, expected versus observed behavior and pass/fail. Test at least API 26 and API 35 where devices are available. Repeat app switching and locking while OCR is in flight to check for delayed results. Use only synthetic inputs and redact any screenshots before attaching them to an issue.

The manifest does not declare Internet permission and disables Android backup. Recheck both properties in the merged manifest after dependency updates. A manifest review alone does not establish runtime privacy guarantees.

If any capture continues outside the intended scope, stop the session and report the issue before distributing a build.
