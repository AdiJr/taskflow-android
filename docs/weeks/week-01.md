# Week 1: Platform internals, process death, lifecycle (Modules 1-2)

## Goal
Be able to explain, in 5 minutes, what happens from tapping the icon to first frame, and what survives rotation, backgrounding and process death.

## Read (~1.5h)
- M1: Binder, Zygote, ART, process model, app startup
- M2: Activity/Service/BroadcastReceiver/ContentProvider lifecycles, process priority (LMK)
- Questions to answer in notes: Who forks the app process? What is the oldest-living component? Why can `Application` be recreated without any Activity?

## Build (~2h): the Lifecycle lab
Code is in `feature/debug/LifecycleDebugScreen.kt`, `MainActivity`, `TaskflowApp`. Extend it:
1. [ ] Add a `ViewModel` counter and show it next to the others (survives rotation, not process death).
2. [ ] Add `SavedStateHandle` to that ViewModel (survives both). Record the table below.
3. [ ] Log the process start reason (`ActivityManager.getHistoricalProcessExitReasons`) and show the last exit reason on screen.
4. [ ] Add a foreground `Service` stub and observe how it changes process priority (`adb shell dumpsys activity processes`).

## Break it (~1h)
- Rotate the device.
- Background the app, then `adb shell am kill dev.taskflow.debug`, then reopen from Recents.
- Developer options -> "Don't keep activities".
- `adb shell am send-trim-memory dev.taskflow.debug RUNNING_CRITICAL`
- Fill in:

| State holder | Rotation | Don't keep activities | Process death |
|---|---|---|---|
| remember | | | |
| rememberSaveable | | | |
| ViewModel | | | |
| SavedStateHandle | | | |
| Top-level var | | | |

## ADR (~0.5h)
`docs/adr/0001-state-survival-strategy.md`: what state goes where (UI state, drafts, in-flight operations)? Preview of week 3's decision.

## Explain (~0.5h)
Whiteboard: "User opens app, gets a call, comes back 10 minutes later and the process was killed. What does the user see and why?"

## Notes
(Write findings here.)
