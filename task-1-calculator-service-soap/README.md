# Task 1 — Calculator Service (SOAP)

## Goal
A SOAP-based calculator service that orchestrates four arithmetic operations (Add, Subtract, Multiply, Divide) by delegating each operation to a separate backend SOAP call, rather than performing the calculation inline.

## Architecture
```
SOAP Input
   -> Try/Catch
       -> Prepare_Backend (Compute)
           -> routes to one of:
                Cal-Add / Cal-Sub / Cal-Mul / Cal-Div (SOAP Request nodes)
           -> Build_Backend (Compute)
       -> On success: Transform_Success -> Log_Success
       -> On failure: Build_Error_Response -> Log_Error
   -> SOAP Reply
```

## Key Details
- Entry point is a **SOAP Input** node consuming a WSDL-defined service.
- A **Try/Catch** node isolates failures from the main processing path.
- The `Prepare_Backend` compute node builds the outbound request and routes it to the correct backend operation.
- Each arithmetic operation is implemented as an outbound **SOAP Request** node calling a separate backend service, rather than being computed directly in ESQL — this was a deliberate exercise in service orchestration.
- Success and error paths are logged separately (`Log_Success` / `Log_Error`) before the final `SOAP Reply`.

## Technologies
- IBM ACE v12
- SOAP Input / SOAP Request / SOAP Reply nodes
- WSDL definitions
- ESQL compute modules
- Try/Catch error isolation
