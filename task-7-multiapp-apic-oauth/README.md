# Task 7 — Multi-App ACE + APIC Solution

## Goal
A full integration solution combining multiple ACE applications with dynamic routing, secured through IBM API Connect with OAuth2.

## Architecture
```
Client -> API Connect (OAuth2 client credentials)
   -> ACE Gateway App
       -> Dynamic routing (via shared external JSON config) to:
            Worker App 1
            Worker App 2
            Worker App 3
   -> SQL Server logging
```

## Key Details
- Multiple ACE applications share a single **external JSON configuration file** used to drive **dynamic routing** to one of three worker apps.
- Security enforced at the API layer using **OAuth2 client credentials** grant, managed through **IBM API Connect**.
- Used the **WSDL-to-REST wizard** in API Connect to expose a SOAP-based backend as a REST API product.
- Configured **SSL certificate trust** to allow the ACE integration server to call out to **CP4I (Cloud Pak for Integration)** securely.
- All transactions logged to **SQL Server**.
- Published as a complete, working solution.

## Technologies
- IBM ACE v12, IBM API Connect, CP4I
- OAuth2 client credentials
- WSDL-to-REST wizard
- SSL certificate trust configuration
- SQL Server logging
- Shared external JSON configuration for dynamic routing
