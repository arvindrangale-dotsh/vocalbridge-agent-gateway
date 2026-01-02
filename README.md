# Agent Gateway - Multi-Tenant AI Platform

This project implements a multi-tenant agent gateway that integrates with mocked AI providers and demonstrates reliability features, usage and billing analytics, and clean extensible architecture.

The focus is on product thinking, multi-tenant correctness, extensibility, and reliability rather than real AI accuracy.

---

## Modules Overview

- Multi-tenant core with API key isolation
- Agent management with primary and fallback providers
- Unified conversation API
- Mocked AI provider adapters (VendorA, VendorB)
- Reliability (timeouts, retries, fallback)
- Usage metering and billing preview
- Voice channel (mocked STT/TTS)
- React dashboard
- Idempotent message handling

---

## Tech Stack

Backend: Java 17, Spring Boot  
Frontend: React  
Database: MySQL  
Build Tools: Maven, npm  

---

## How to Run

### Backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs at:
http://localhost:8080

---

### Frontend

```bash
cd frontend
npm install
npm start
```

Frontend runs at:
http://localhost:3000

---

## Database Setup

```sql
CREATE DATABASE vocalbridge;
```

Update credentials in:
backend/src/main/resources/application.yml

---

## Seed Data

```bash
mysql -u root -p vocalbridge < seed-data/seed.sql
```

Creates:
- 2 tenants
- 3 agents with different provider configurations

---

## Authentication

All APIs require:

X-API-Key: <tenant-api-key>

All data access is tenant-scoped.

---

## Sample API

### Create Conversation Session

```bash
curl -X POST http://localhost:8080/api/conversations/start \
  -H "X-API-Key: tenant-key-1" \
  -H "Content-Type: application/json" \
  -d '{"agentId":1,"customerId":"customer-1"}'
```

---

### Send Message

```bash
curl -X POST http://localhost:8080/api/conversations/{sessionId}/message \
  -H "X-API-Key: tenant-key-1" \
  -H "Idempotency-Key: msg-1" \
  -H "Content-Type: text/plain" \
  -d "Check invoice"
```

---

## Voice API (Bonus)

```bash
curl -X POST http://localhost:8080/api/voice/message \
  -H "X-API-Key: tenant-key-1" \
  -F "primaryProvider=vendorA" \
  -F "fallbackProvider=vendorB" \
  -F "audio=@sample.wav"
```

---

## Tests

```bash
cd backend
mvn test
```

Includes unit tests and one integration test validating message to usage billing.

---

## Architecture

See ARCHITECTURE.md for HLD, LLD, retry/fallback logic, and idempotency approach.
