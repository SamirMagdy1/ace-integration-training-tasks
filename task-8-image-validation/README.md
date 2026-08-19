# Task 8 — Image Validation Service

## Goal
A REST/HTTP service that validates images using custom Java logic embedded in the ACE flow.

## Architecture
```
HTTP Input
   -> Java Compute (custom image validation logic)
   -> BuildSuccess (ESQL) or BuildError (ESQL)
   -> HTTP Reply
```

## Key Details
- Entry point is a plain **HTTP Input** node.
- Core validation logic implemented in a **JavaCompute node** (`ImageValidation_JavaCompute.java`) rather than ESQL — used to leverage Java libraries/capabilities not easily available in ESQL for image validation.
- ESQL is used only downstream, to build the success (`BuildSuccess`) and error (`BuildError`) response payloads.
- Response returned via **HTTP Reply**.

## Technologies
- IBM ACE v12
- HTTP Input / HTTP Reply nodes
- JavaCompute node (Java)
- ESQL compute modules (response building)
