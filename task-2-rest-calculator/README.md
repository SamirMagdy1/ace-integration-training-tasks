# Task 2 — REST API Calculator

## Goal
A REST-based calculator API built from an OpenAPI specification, with full logging and error handling.

## Architecture
```
REST API (OpenAPI-defined)
   -> ESQL Compute (calculation logic)
   -> HTTP Request (if calling out) 
   -> SQL Server logging (ODBC/PASSTHRU)
   -> Catch / Failure paths for error handling
```

## Key Details
- API contract defined via an **OpenAPI YAML** specification.
- Core calculation logic implemented in **ESQL compute modules**.
- Uses an **HTTP Request** node where external calls are needed.
- All transactions logged to **SQL Server** via ODBC using `PASSTHRU` statements.
- Full error handling implemented across both **Catch** and **Failure** terminal paths, ensuring errors are captured and logged consistently.

## Technologies
- IBM ACE v12
- REST API / OpenAPI (Swagger)
- ESQL compute modules
- HTTP Request node
- SQL Server via ODBC (PASSTHRU)
- Catch / Failure error handling
