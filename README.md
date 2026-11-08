# Taskflow

Companion app for learning **Android system design** (roadmap: https://www.androidengineers.in/roadmap/system-design).
An offline-first, collaborative task manager (Todoist-like), grown over 16 weeks. Each week: read, decide (ADR), build, break it, explain.

## Layout

```
app/        Android app (single module, package-by-feature; modularized in week 10)
backend/    Fake server (Ktor, added week 2) with a flaky mode
docs/
  plan.md           16-week schedule
  weeks/week-NN.md  Per-week guide: reading, build tasks, break-it experiments
  adr/              Architecture Decision Records (copy 0000-template.md)
```

## Getting started

1. Open in Android Studio (JDK 17+), sync, run the `app` configuration on an emulator.
2. Read `docs/plan.md`, then start `docs/weeks/week-01.md`.
3. `./gradlew :app:testDebugUnitTest` runs unit tests.

## Conventions

- No DI framework yet: wiring is manual in `AppContainer`. Revisit in week 10.
- Every non-trivial decision gets a one-page ADR in `docs/adr/`.
- Measure before optimizing; log experiments in the week file under "Notes".
