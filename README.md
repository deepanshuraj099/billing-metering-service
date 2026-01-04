# billing-metering-service (Metering)

## Overview
Metering service ingests usage events, rates them using plan info from Core service, and maintains invoices.

## Prereqs
- Java 17 + Maven
- PostgreSQL
- Core service running (GET /api/v1/subscriptions/{id})

## Build & Run
1. Build:
   mvn -DskipTests package

2. Run (local):
   java -jar target/metering-service-0.0.1-SNAPSHOT.jar

3. Or using Docker:
   docker build -t metering-service .
   docker run -e METER_DB_URL=jdbc:postgresql://host:5432/billing -e METER_DB_USER=postgres -e METER_DB_PASS=postgres -p 8082:8082 metering-service

## Env variables (application.yml)
- METER_DB_URL
- METER_DB_USER
- METER_DB_PASS
- METER_PORT (default 8082)
- CORE_SERVICE_BASE_URL (default http://localhost:8081)
- TAX_RATE (default 0.18)

## Sample curl
# Post usage (subscriptionId must exist in Core)
curl -X POST http://localhost:8082/api/v1/meter/usage \
-H "Content-Type: application/json" \
-d '{"subscriptionId":1,"eventType":"api_call","units":10}'

# Get invoice
curl http://localhost:8082/api/v1/invoices/1
