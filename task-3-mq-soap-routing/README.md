# Task 3 — MQ-Based SOAP Routing

## Goal
A multi-application architecture that routes HTTP client requests through IBM MQ queues to a SOAP backend (dneonline.com), with reliable async correlation and transaction logging.

## Architecture
```
HTTP Client -> App 1 (HTTP Input, JSON)
   -> MQ Output -> [MQ Queue] -> MQ Input -> App 2
       -> JSON to SOAP transformation
       -> SOAP Request to backend (dneonline.com)
       -> SOAP to JSON transformation
   -> [MQ Queue] -> MQ Input -> App 1
       -> HTTP Reply (correlated back to original client via RequestIdentifier)

Failed messages -> Backout Queue
```

## Key Details
- Multiple ACE applications communicate via **IBM MQ queues** rather than direct HTTP calls.
- Requests arrive as **JSON** and are transformed to **SOAP** to call the external backend, then transformed back to JSON for the response.
- Since the HTTP client is async and MQ is used as the transport in between, the original **HTTP RequestIdentifier** is preserved by encoding it with **BASE64ENCODE** and carrying it through the MQ message, so the correct response can be correlated back to the original HTTP request.
- Every transaction is logged to **SQL Server**.
- A **backout queue** is configured to catch messages that repeatedly fail processing.

## Technologies
- IBM ACE v12, IBM MQ
- JSON ↔ SOAP transformation (ESQL)
- BASE64ENCODE for RequestIdentifier preservation
- SQL Server transaction logging
- MQ backout queue configuration
