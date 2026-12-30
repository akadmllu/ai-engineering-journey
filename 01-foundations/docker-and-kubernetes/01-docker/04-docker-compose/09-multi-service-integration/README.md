# Spring Boot + MySQL + Kafka — Multi-Service Integration

## Project Objective

Build a production-oriented, event-driven Spring Boot application integrating MySQL and Apache Kafka using Docker.

The project focuses on understanding distributed systems concepts through practical implementation, including reliable event publishing, transaction management, concurrency, failure recovery and idempotent message processing.

**Primary goal:** Build a project that demonstrates the engineering decisions and trade-offs expected from a Senior Backend Engineer.

---

## Technology Stack

| Technology | Version / Purpose |
|---|---|
| Java | 21 |
| Spring Boot | 4.2.1 |
| Spring Data JPA | Persistence |
| MySQL | 8.4 |
| Apache Kafka | 4.4.0 |
| Spring Kafka | Messaging integration |
| Maven | Build management |
| Docker | Containerization |
| Docker Compose | Multi-container orchestration |

---

# Learning Roadmap & Progress Tracker

## Phase 1 — Spring Boot and MySQL Integration

**Objective:** Establish the employee management application and integrate it with MySQL.

| No. | Topic | Status |
|---|---|---|
| 1.1 | Spring Boot project setup | ✅ Completed |
| 1.2 | Maven dependencies and configuration | ✅ Completed |
| 1.3 | Employee JPA entity | ✅ Completed |
| 1.4 | Spring Data JPA repository | ✅ Completed |
| 1.5 | Request and response DTOs | ✅ Completed |
| 1.6 | REST API — Create Employee | ✅ Completed |
| 1.7 | REST API — Retrieve Employees | ✅ Completed |
| 1.8 | MySQL integration | ✅ Completed |
| 1.9 | Application validation and exception handling | 🔄 Review / enhancement |

## Phase 2 — Apache Kafka Fundamentals and Integration

**Objective:** Integrate Kafka with Spring Boot and understand producer-consumer communication.

| No. | Topic | Status |
|---|---|---|
| 2.1 | Kafka architecture and broker fundamentals | 🔄 Practical integration completed; theory revision pending |
| 2.2 | Topics and partitions | 🔄 Basic understanding; deeper study pending |
| 2.3 | Kafka producer | ✅ Implemented |
| 2.4 | Kafka consumer | ✅ Implemented |
| 2.5 | KafkaTemplate | ✅ Implemented |
| 2.6 | KafkaListener | ✅ Implemented |
| 2.7 | Serialization and deserialization | ✅ Implemented |
| 2.8 | Consumer groups | 🔄 Basic integration completed; deeper study pending |
| 2.9 | Offset management | ⏳ Pending deeper study |
| 2.10 | Producer acknowledgement and delivery semantics | 🔄 In progress |
| 2.11 | Producer idempotence | 🔄 Configuration encountered; theory and testing pending |

## Phase 3 — Transactional Outbox Pattern

**Objective:** Solve the dual-write problem and implement reliable event publication.

**Current progress:** Core Outbox flow is implemented and has successfully published events. Claim tokens, conditional status updates, per-event status handling and basic retry counting are present. Production-grade retry policy, permanent failure handling, lease recovery and stale-worker tests remain.

| No. | Topic | Status |
|---|---|---|
| 3.1 | Understanding the dual-write problem | ✅ Completed |
| 3.2 | Transactional Outbox architecture | ✅ Completed |
| 3.3 | OutboxEvent entity | ✅ Implemented |
| 3.4 | Outbox status enum | ✅ Implemented |
| 3.5 | Outbox repository | ✅ Implemented |
| 3.6 | Transactional employee + Outbox persistence | ✅ Implemented and tested |
| 3.7 | JSON event serialization | ✅ Implemented and tested |
| 3.8 | Scheduled Outbox polling | ✅ Implemented |
| 3.9 | Event claiming using FOR UPDATE SKIP LOCKED | ✅ Implemented |
| 3.10 | Publisher identity and claim tokens | ✅ Implemented; concept understood |
| 3.11 | Kafka acknowledgement handling | ✅ Implemented; failure-window testing pending |
| 3.12 | Individual event status updates | ✅ Implemented; failure-window testing pending |
| 3.13 | Retry handling and retry count | 🔄 Basic retry and counter implemented; policy/testing pending |
| 3.14 | Exponential backoff and jitter | ⏳ Pending |
| 3.15 | Maximum retry attempts | ⏳ Pending |
| 3.16 | Failed / dead event handling | ⏳ Pending |
| 3.17 | Lease expiry and crash recovery | 🔄 Lease implementation present; recovery testing pending |
| 3.18 | Stale publisher protection | 🔄 Conditional claim-token updates implemented; stale-worker test pending |
| 3.19 | Outbox cleanup and retention strategy | ⏳ Pending |

## Phase 4 — Idempotent Consumer

**Objective:** Prevent duplicate business processing when Kafka delivers the same event multiple times.

**Current progress:** Core implementation is in place. A first delivery and replay of the same event ID were verified; `processed_events` and `employee_event_audit` each retained exactly one row. The next practical exercise is to force an exception after the idempotency insert and verify transaction rollback.

| No. | Topic | Status |
|---|---|---|
| 4.1 | At-least-once delivery semantics | ✅ Concept understood |
| 4.2 | Understanding duplicate message scenarios | ✅ Concept understood |
| 4.3 | Designing event ID-based deduplication | ✅ Concept understood |
| 4.4 | ProcessedEvent entity | ✅ Implemented |
| 4.5 | ProcessedEvent repository | ✅ Implemented (`INSERT IGNORE`) |
| 4.6 | Unique event ID constraint | ✅ Implemented through event ID primary key / database uniqueness |
| 4.7 | Transactional consumer processing | ✅ Implemented with `@Transactional` service method |
| 4.8 | Atomic business operation + processed event persistence | ✅ Implemented; rollback failure test pending |
| 4.9 | Kafka offset and DB transaction coordination | 🔄 At-least-once/redelivery behaviour discussed; configuration and failure testing pending |
| 4.10 | Duplicate delivery testing | ✅ Verified by replaying same event; both DB counts remained 1 |
| 4.11 | Consumer crash recovery testing | ⏳ Pending |

## Phase 5 — Concurrency and Failure Handling

**Objective:** Verify application behaviour under concurrent processing and infrastructure failures.

| No. | Topic | Status |
|---|---|---|
| 5.1 | Multiple publisher instances | ⏳ Pending |
| 5.2 | Concurrent row claiming | 🔄 Basic implementation; testing pending |
| 5.3 | SKIP LOCKED behaviour | 🔄 Query implemented; concurrent behaviour testing pending |
| 5.4 | Publisher crash after claiming | ⏳ Pending |
| 5.5 | Publisher crash after Kafka acknowledgement | ⏳ Pending |
| 5.6 | Kafka broker unavailable | ⏳ Pending |
| 5.7 | Database unavailable | ⏳ Pending |
| 5.8 | Partial batch failure | 🔄 Design understood; runtime testing pending |
| 5.9 | Malformed / poison events | ⏳ Pending |
| 5.10 | Consumer crash and redelivery | ⏳ Pending |
| 5.11 | Concurrent duplicate consumer processing | ⏳ Pending |

## Phase 6 — Observability and Production Readiness

**Objective:** Make the application observable, configurable and operationally reliable.

| No. | Topic | Status |
|---|---|---|
| 6.1 | Spring Boot Actuator | ⏳ Pending |
| 6.2 | Application health checks | ⏳ Pending |
| 6.3 | Kafka connectivity monitoring | ⏳ Pending |
| 6.4 | Structured logging | ⏳ Pending |
| 6.5 | Event ID-based log correlation | ⏳ Pending |
| 6.6 | Pending Outbox metrics | ⏳ Pending |
| 6.7 | Failed event metrics | ⏳ Pending |
| 6.8 | Retry metrics | ⏳ Pending |
| 6.9 | Environment-based configuration | 🔄 Basic configuration exists; review pending |
| 6.10 | Database indexing and query optimization | 🔄 Initial index implemented; review pending |
| 6.11 | Graceful shutdown | ⏳ Pending |
| 6.12 | Integration testing | ⏳ Pending |

## Phase 7 — Docker Compose Integration

**Objective:** Run the complete application and infrastructure in containers.

| No. | Topic | Status |
|---|---|---|
| 7.1 | Spring Boot Dockerfile | ⏳ Pending |
| 7.2 | Multi-stage Docker build | ⏳ Pending |
| 7.3 | Non-root application container | ⏳ Pending |
| 7.4 | Docker Compose application service | ⏳ Pending |
| 7.5 | MySQL service configuration | 🔄 Existing infrastructure configured |
| 7.6 | Kafka service configuration | 🔄 Existing infrastructure configured |
| 7.7 | Internal Docker networking | 🔄 Basic networking configured |
| 7.8 | Environment variable configuration | ⏳ Pending |
| 7.9 | Health checks | 🔄 Infrastructure basics covered; final integration pending |
| 7.10 | Service dependency management | ⏳ Pending |
| 7.11 | Persistent database volumes | 🔄 Existing volume configured |
| 7.12 | Graceful container shutdown | ⏳ Pending |
| 7.13 | Complete multi-service integration testing | ⏳ Pending |

## Phase 8 — Final Validation and Interview Preparation

**Objective:** Validate the complete implementation and prepare to explain architectural decisions.

| No. | Topic | Status |
|---|---|---|
| 8.1 | End-to-end employee creation flow | ⏳ Pending |
| 8.2 | End-to-end event publication | ⏳ Pending |
| 8.3 | End-to-end idempotent consumption | ⏳ Pending |
| 8.4 | Failure recovery demonstration | ⏳ Pending |
| 8.5 | Concurrent publisher demonstration | ⏳ Pending |
| 8.6 | Architecture documentation | 🔄 In progress |
| 8.7 | Architecture and sequence diagrams | ⏳ Pending |
| 8.8 | Trade-off analysis | ⏳ Pending |
| 8.9 | Senior-level Kafka interview questions | ⏳ Pending |
| 8.10 | Transactional Outbox design interview | ⏳ Pending |
| 8.11 | Project walkthrough and mock interview | ⏳ Pending |

---

# Current Project Architecture

```text
Client
  |
  v
EmployeeController
  |
  v
EmployeeService (@Transactional)
  |
  +------> Employee Table
  |
  +------> Outbox Events Table
                 |
                 v
          OutboxClaimService
                 |
                 v
            OutboxPublisher
                 |
                 v
        EmployeeEventProducer
                 |
                 v
             Kafka Broker
                 |
                 v
        EmployeeEventConsumer
                 |
                 v
         Idempotent Processing
                 |
                 v
       EmployeeEventProcessingService
          (@Transactional)
                 |
          +------+------+
          |             |
          v             v
   processed_events  employee_event_audit
   (deduplication)   (business side effect)
```

---

# Project Directory Structure

```text
09-multi-service-integration/
│
├── README.md
├── compose.yaml
│
└── employee-service/
    ├── pom.xml
    ├── Dockerfile
    │
    └── src/
        └── main/
            ├── java/
            │   └── com/manga/employee_service/
            │       ├── config/
            │       ├── controller/
            │       ├── consumer/
            │       ├── dto/
            │       ├── entity/
            │       ├── event/
            │       ├── producer/
            │       ├── repository/
            │       └── service/
            │
            └── resources/
                └── application.yml
```

---

# Current Progress Snapshot

| Area | Status |
|---|---|
| Spring Boot + MySQL CRUD foundation | Core implementation completed; validation/exception-handling review remains |
| Kafka producer/consumer integration | Implemented and running; deeper Kafka theory and offset semantics remain |
| Transactional Outbox | Core implementation and successful publishing verified; resilience tests and production retry policy remain |
| Idempotent consumer | Core implementation verified; duplicate replay confirmed to create only one processed-event row and one audit row |
| Consumer transaction rollback | Next test; temporary exception has been planned but not yet executed |
| Concurrency/failure handling | Partially implemented/designed; systematic runtime tests remain |
| Observability and production readiness | Not started beyond basic logging/configuration |
| Full Docker Compose application deployment | Infrastructure exists; app container and full integration remain |

**Important:** Implementation progress is not the same as interview-track completion. Kafka, Microservices and distributed-systems theory still need dedicated revision and assessment in their respective learning tracks.

---

# Progress Tracking Rules

1. A topic is marked **Completed** only after implementation, testing and demonstrated understanding.
2. Basic implementation does not automatically mean production readiness.
3. Design understanding and practical implementation are tracked separately where appropriate.
4. Failure scenarios must be tested before marking reliability topics complete.
5. Previously completed topics will not be restarted unnecessarily.
6. The README will be updated as we complete each phase.

---

# Immediate Next Steps

**Current phase: Phase 4 — Idempotent Consumer (failure testing)**

| Priority | Task | Next action |
|---|---|---|
| 1 | Force an exception after inserting the processed-event ID | In progress |
| 2 | Verify both consumer DB writes roll back together | Pending |
| 3 | Verify redelivery can process the event again after rollback | Pending |
| 4 | Review Kafka offset acknowledgement and retry behaviour | Pending |
| 5 | Test consumer crash/redelivery behaviour | Pending |
| 6 | Return to Outbox lease, stale-claim and broker-failure tests | Pending |

**Current milestone:** Finish the consumer transaction rollback test, then continue the remaining reliability tests across the Outbox publisher and Kafka consumer.


## Interview Preparation Checklist – Transactional Outbox & Kafka

The following topics should be understood and explainable with practical examples from this project.

| Interview topic | What you should be able to explain |
|---|---|
| Dual-write problem | Why direct DB + Kafka writes are unsafe |
| Transactional Outbox | How it guarantees durable event recording |
| At-least-once delivery | Why duplicate messages are possible |
| Idempotency | How duplicate business processing is prevented |
| Row-level locking | How concurrent publishers claim different records |
| Lease expiry | How crashed publishers are recovered |
| Claim tokens | How stale workers are prevented from overwriting newer claims |
| Retry strategy | How transient and permanent failures are handled |
| Kafka offsets | How message acknowledgement and redelivery work |
| Batch processing | How memory and database load are controlled |
| Observability | How we identify stuck or failing events |

**Completion criteria:** A topic is complete only when I can explain the concept, describe its implementation in this project, discuss failure scenarios, and answer related senior-level interview questions.