# 16-week plan (~4-5 h/week)

Weekly rhythm: **Read 1.5h, Build 2h, ADR 0.5h, Explain out loud 0.5h**. Skip a topic rather than carry a week over.
Weeks marked (client) are best done on your work app, with findings summarized here.

| Wk | Modules | Focus | Build / exercise |
|---|---|---|---|
| 1 | M1-2 | Platform internals, process death, lifecycle | Lifecycle lab screen, `adb shell am kill` experiments |
| 2 | M7 | Networking | Ktor backend with flaky mode, typed error model, DispatcherProvider |
| 3 | M8 (+M4-6 skim) | Caching, single source of truth | Room-backed TaskRepository, task list + editor with sealed UI state |
| 4 | M9 | Sync part 1 | Outbox table, WorkManager, idempotency keys |
| 5 | M9 | Sync part 2 | Server versioning, conflict resolution, two-device test |
| 6 | M16 | Database design | Migration + test, FTS search, Paging |
| 7 | - | Review | Chaos-test sync, write sync design doc |
| 8 | M10 | Memory (client) | LeakCanary, Memory Profiler |
| 9 | M11 | Performance (client) | Macrobenchmark, Baseline Profile |
| 10 | M13-15 | Modularization (client) | Module graph audit; split Taskflow if cheap; DI ADR |
| 11 | M12 | Battery / network | FCM-triggered sync instead of polling |
| 12 | M17 | Security | Threat model, encrypted DB |
| 13 | M20 | Testing architecture | Fake sync engine, virtual-clock tests |
| 14 | M21-22 | Case studies: feed, chat | 45-min paper designs |
| 15 | M23-24 | Case studies: ride-share, e-commerce | 45-min paper designs |
| 16 | M29-30 | Instagram, Twitter/X, interview framework | Two timed mock designs, recorded |

## Case-study template (weeks 14-16)
Requirements -> API -> data model -> client architecture -> sync/caching -> failure modes -> metrics -> trade-offs.
