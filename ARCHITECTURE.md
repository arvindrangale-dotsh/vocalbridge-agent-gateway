# Architecture – Agent Gateway

This document describes the architecture, design decisions, and trade-offs for the Agent Gateway – Multi-Tenant AI Platform.

---

## High-Level Design (HLD)

### Core Components

1. API Gateway (Spring Boot)
   - Exposes REST APIs for tenants, agents, conversations, usage, and voice
   - Stateless and horizontally scalable

2. Tenant & Agent Management
   - Tenants are identified via API keys
   - Each tenant manages multiple agents with independent configurations

3. Conversation Engine
   - Creates and manages conversation sessions
   - Persists user and assistant messages
   - Enforces idempotency to avoid duplicate processing

4. AI Provider Layer
   - Vendor-agnostic adapter interface
   - Mock implementations for VendorA and VendorB

5. Usage & Billing Module
   - Tracks token usage per request
   - Calculates cost using a fixed pricing table
   - Exposes aggregated analytics

6. Voice Channel (Bonus)
   - Mocked Speech-to-Text (STT)
   - Mocked Text-to-Speech (TTS)
   - Reuses the same conversation and billing pipeline

7. React Dashboard
   - API key based login
   - Agent creation and management
   - Chat and usage analytics views

---

## Multi-Tenancy & Isolation

- Each request includes an X-API-Key header
- API key resolves to a tenant
- All database operations are scoped by tenantId
- No shared state across tenants
- Cross-tenant access is prevented by design

---

## Reliability & Failure Handling

### Timeouts
- Provider calls are protected by timeouts

### Retries
- Transient failures (HTTP 500, HTTP 429, timeouts) are retried
- Backoff strategy applied between retries

### Fallback
- If the primary provider fails, fallback provider is invoked when configured

### Error Handling
- Structured error responses
- No stack traces leaked to clients

---

## Scaling Plan

- Stateless backend allows horizontal scaling
- Load balancer distributes traffic
- Database read replicas can be used for analytics
- Async processing can be added for long-running tasks

---

## Low-Level Design (LLD)

### Database Schema

Tenant
- id
- name
- api_key

Agent
- id
- tenant_id
- name
- primary_provider
- fallback_provider
- system_prompt

Conversation Session
- id
- tenant_id
- agent_id
- customer_id
- created_at

Message
- id
- session_id
- role
- content
- created_at

Usage Event
- id
- tenant_id
- agent_id
- session_id
- provider
- tokens_in
- tokens_out
- cost
- created_at

Idempotency Key
- key
- response_hash
- created_at

---

## Provider Adapter Pattern

- AIProvider interface defines provider contract
- Each provider implements:
  - name()
  - chat(message)

Benefits:
- Easy to add new vendors
- Core logic remains unchanged
- Vendor-agnostic design

---

## Retry, Fallback & Idempotency Flow

1. Client sends message with optional Idempotency-Key
2. Server checks if the key was already processed
3. Primary provider is invoked
4. Retries applied on transient failures
5. Fallback provider used if configured
6. Usage and response are persisted
7. Response cached against idempotency key

---

## Observability

- Structured application logs
- Correlation IDs across request lifecycle
- Clear logging for provider failures and fallbacks

---

## Trade-offs & Future Enhancements

Trade-offs:
- Providers are mocked to stay vendor-agnostic
- Synchronous processing for simplicity

Future Enhancements:
- Async message processing
- Real STT/TTS integration
- Metrics and distributed tracing
- Role-based access control
- Plugin/tool framework expansion

---

## Summary

This architecture emphasizes:
- Correct multi-tenant isolation
- Clean separation of concerns
- Extensibility for new providers and channels
- Reliability and debuggability
