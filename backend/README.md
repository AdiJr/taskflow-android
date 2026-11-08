# Backend (week 2)

A small Ktor server with a `/chaos` mode, built in week 2. Planned API:

- `GET /tasks?since=<version>`: delta fetch
- `POST /mutations`: batch of client mutations, each with an idempotency key
- Chaos flags: latency, random 5xx, dropped connections, duplicated and out-of-order responses

Nothing is implemented yet.
