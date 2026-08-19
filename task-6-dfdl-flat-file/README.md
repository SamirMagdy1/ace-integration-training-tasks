# Task 6 — DFDL Flat File Integration

## Goal
Parse and generate fixed-length flat files (IPN format) using a custom DFDL schema built from scratch.

## Architecture
```
FileInput (reads fixed-length flat file, DFDL-parsed)
   -> Compute (business logic / transformation)
   -> FileOutput (writes fixed-length flat file, DFDL-serialized)
```

## Key Details
- Built a **DFDL schema from scratch** in the ACE Toolkit to describe the fixed-length IPN request/response layouts (`DmdReq` / `DmdResp`).
- Simple, focused message flow: **FileInput → Compute → FileOutput**.
- Main challenge was correctly modeling fixed-length field definitions and offsets in DFDL so that both parsing (input) and serialization (output) worked correctly — an initial issue with the output file generation was identified and resolved.

## Technologies
- IBM ACE v12
- DFDL (Data Format Description Language)
- FileInput / FileOutput nodes
- ESQL compute logic
