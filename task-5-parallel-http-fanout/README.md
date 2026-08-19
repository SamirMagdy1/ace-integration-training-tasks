# Task 5 — Parallel HTTP Fan-Out

## Goal
Fan out a single request into three parallel asynchronous HTTP calls to mock endpoints, then aggregate the responses.

## Architecture
```
Request In
   -> Fan-out to 3 parallel HTTP Request nodes (Postman Mock HTTPS endpoints)
   -> MQ Aggregate nodes (aggregate responses)
   -> Combined response out
```

- URLs for the mock endpoints managed via a **Policy Project**.
- Policy property values resolved at runtime via a **JavaCompute node**.

## Key Details
- Implements a **parallel async fan-out** pattern: one incoming request triggers three simultaneous outbound HTTP calls to Postman Mock HTTPS endpoints.
- Uses **IBM MQ Aggregate nodes** (AggregateControl / AggregateRequest / AggregateReply) to collect and combine the three responses.
- Endpoint URLs are externalized using a **Policy Project** instead of being hardcoded.
- A **JavaCompute node** resolves policy property values at runtime, since ESQL had limitations accessing certain policy APIs directly.
- **Known limitation:** encountered a fundamental incompatibility between MQ **Aggregate nodes** and **HTTPInput correlation** — the Aggregate pattern is designed around MQ correlation, which conflicts with how HTTPInput manages its own async reply correlation. This was documented as a key learning/limitation of the task rather than fully resolved.

## Technologies
- IBM ACE v12, IBM MQ Aggregate nodes
- Parallel async HTTP Request nodes
- Policy Projects
- JavaCompute node
