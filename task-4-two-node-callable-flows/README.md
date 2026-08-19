# Task 4 — Two-Node Callable Flows

## Goal
A two-node ACE architecture (NODE1 / NODE2) demonstrating REST-to-API integration with filtering logic, and migrating inter-application communication from HTTP to Callable Flows.

## Architecture
```
NODE1
   -> REST API entry point
   -> ESQL filter logic (6 filter conditions)
   -> [Inter-app call to NODE2]

NODE2
   -> API processing
```

Communication between NODE1 and NODE2 was initially implemented over **HTTP**, then converted to **Callable Flows** via an **ACE Switch Server**.

## Key Details
- Two separate ACE integration nodes (NODE1, NODE2) simulating a distributed deployment.
- REST-to-API integration with **six ESQL filter conditions** controlling message routing/processing.
- Inter-application communication was refactored from direct **HTTP calls** to **Callable Flows**, using an **ACE Switch Server** to route calls between nodes without exposing HTTP endpoints — improving performance and simplifying the integration.

## Technologies
- IBM ACE v12 (two-node setup)
- REST API
- ESQL filtering logic
- ACE Switch Server
- Callable Flows
