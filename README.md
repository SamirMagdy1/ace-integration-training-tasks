# ValleySoft ACE Integration Training

This repository contains a series of hands-on integration tasks completed during my Integration Developer training at **ValleySoft**, using **IBM App Connect Enterprise (ACE) v12** and **IBM MQ**. The tasks progress from a single SOAP service to multi-application, multi-protocol architectures involving REST, SOAP, MQ, DFDL, and API Connect.

## About

- **Role:** Integration Developer (Middleware)
- **Stack:** IBM App Connect Enterprise v12, IBM MQ, ESQL, Java, DFDL, IBM API Connect, SQL Server
- **Focus areas:** REST/SOAP integration, message routing, transformation, error handling, async correlation, flat-file parsing, API management

## Tasks

| # | Task | Summary | Key Tech |
|---|------|---------|----------|
| 1 | [Calculator Service (SOAP)](./task-1-calculator-service-soap) | SOAP-based calculator orchestrating Add/Sub/Mul/Div via backend SOAP calls | SOAP, ESQL, Try/Catch |
| 2 | [REST API Calculator](./task-2-rest-calculator) | REST calculator with OpenAPI spec, SQL Server logging, full error handling | REST, OpenAPI, ESQL, ODBC |
| 3 | [MQ-Based SOAP Routing](./task-3-mq-soap-routing) | HTTP-to-SOAP routing through MQ queues with JSON↔SOAP transformation | IBM MQ, SOAP, JSON, SQL Server |
| 4 | [Two-Node Callable Flows](./task-4-two-node-callable-flows) | Two-node architecture converted from HTTP inter-app calls to Callable Flows | ACE Switch Server, ESQL |
| 5 | [Parallel HTTP Fan-Out](./task-5-parallel-http-fanout) | Parallel async calls to 3 mock endpoints using MQ Aggregate nodes | MQ Aggregate, Policy Projects, Java |
| 6 | [DFDL Flat File Integration](./task-6-dfdl-flat-file) | Custom DFDL schema for fixed-length flat files | DFDL, FileInput/FileOutput |
| 7 | [Multi-App ACE + APIC Solution](./task-7-multiapp-apic-oauth) | Multi-app solution with dynamic routing, OAuth2, and API Connect | API Connect, OAuth2, SSL |
| 8 | [Image Validation Service](./task-8-image-validation) | REST service validating images via a custom JavaCompute node | JavaCompute, ESQL |

## Notes

Each task folder includes its own README with the goal, architecture, and technical details. Message flows and supporting ESQL/Java code are included where applicable.
