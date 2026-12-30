# Employee Management – Full-Stack Event-Driven Application

A full-stack employee management application built using React, TypeScript, Spring Boot, MySQL and Apache Kafka.

The project demonstrates backend engineering, frontend integration, event-driven architecture, transactional consistency, idempotent message processing and multi-container orchestration using Docker Compose.

## 1. Project Overview

The application provides an employee management interface backed by Spring Boot REST APIs.

Employee data is persisted in MySQL, while Apache Kafka enables asynchronous event communication.

The application also explores distributed systems engineering challenges such as:

- Database and message broker consistency.
- Reliable event publication.
- Duplicate message processing.
- Concurrent event publishing.
- Failure recovery.

The complete application stack is orchestrated through a single Docker Compose configuration.

## 2. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot 4.2.1 | Backend application framework |
| Spring Data JPA | Database persistence |
| Spring Kafka | Kafka integration |
| Spring Web MVC | REST APIs |
| Spring Validation | Request validation |
| React 19 | Frontend UI |
| TypeScript | Frontend development |
| Vite | Frontend development server |
| React Router | Frontend routing |
| MySQL 8.4 | Relational database |
| Apache Kafka 4.4.0 | Event messaging |
| Maven | Backend build management |
| Docker | Application containerization |
| Docker Compose | Multi-container orchestration |

## 3. System Architecture

```text
                    USER
                     |
                     v
              React Frontend
              (TypeScript)
                     |
                     | REST API
                     v
             Spring Boot Backend
              (Employee Service)
                     |
             +-------+-------+
             |               |
             v               v
          MySQL          Outbox Events
                             |
                             v
                       Outbox Publisher
                             |
                             v
                       Kafka Producer
                             |
                             v
                       Kafka Broker
                             |
                             v
                       Kafka Consumer
                             |
                             v
                    Idempotent Processing
                             |
                             v
                  Employee Event Processing
                             |
                      +------+------+
                      |             |
                      v             v
               processed_events  employee_event_audit
```

### Docker Compose Services

The application consists of four primary services:

| Service | Container | Purpose |
|---|---|---|
| frontend | employee-frontend | React application |
| employee-service | employee-service | Spring Boot REST backend |
| mysql | employee-mysql | Database |
| kafka | employee-kafka | Event messaging |

## 4. Key Engineering Implementations

### 4.1 Full-Stack Integration

**React Frontend**

- Employee management interface.
- Employee creation form.
- Employee listing.
- Reusable React components.
- TypeScript-based API and entity models.
- Frontend service layer for backend communication.

**Spring Boot Backend**

- Employee REST APIs.
- Service and repository layers.
- DTO-based request and response handling.
- Database persistence.
- CORS configuration.
- Global exception handling.

### 4.2 Transactional Outbox Pattern

The Transactional Outbox pattern addresses the dual-write problem.

Implementation includes:

- Employee and Outbox event persistence within the same database transaction.
- Scheduled Outbox polling.
- Event claiming using `FOR UPDATE SKIP LOCKED`.
- Publisher identity and claim tokens.
- Kafka acknowledgement handling.
- Conditional event status updates.
- Basic retry counting.

Advanced retry policies, permanent failure handling and systematic recovery testing remain ongoing.

### 4.3 Idempotent Consumer

The consumer implements event-ID-based deduplication.

Implementation includes:

- Processed event tracking.
- Unique event ID constraint.
- Transactional consumer processing.
- Duplicate event detection.
- Employee event audit persistence.

Duplicate event replay has been verified, with only one processed-event record and one audit record retained.

Transaction rollback and consumer crash-recovery tests remain pending.

### 4.4 Docker Compose Integration

All four services are orchestrated through one Compose configuration.

Implemented infrastructure includes:

- Separate frontend and backend containers.
- MySQL and Kafka containers.
- Internal Docker networking.
- Environment-based service configuration.
- Persistent MySQL and Kafka volumes.
- MySQL health checks.
- Kafka health checks.
- Service dependency management.

The frontend currently uses the Vite development server inside its container.

## 5. Project Directory Structure

```text
09-multi-service-integration/
│
├── README.md
├── compose.yaml
│
├── mysql/
│
├── employee-frontend/
│   ├── Dockerfile
│   ├── package.json
│   ├── package-lock.json
│   ├── vite.config.ts
│   └── src/
│       ├── components/
│       │   ├── employees/
│       │   └── layout/
│       ├── pages/
│       ├── services/
│       ├── types/
│       ├── App.tsx
│       ├── App.css
│       └── main.tsx
│
└── employee-service/
    ├── Dockerfile
    ├── pom.xml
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
            │       ├── exception/
            │       ├── producer/
            │       ├── repository/
            │       └── service/
            │
            └── resources/
                └── application.yml
```

## 6. Running the Application

### Prerequisites

- Docker Desktop
- Docker Compose

### Start the complete application

Navigate to the project root:

```powershell
cd 09-multi-service-integration
```

Start all services:

```powershell
docker compose up --build -d
```

Check container status:

```powershell
docker compose ps
```

View application logs:

```powershell
docker compose logs -f
```

View individual service logs:

```powershell
docker compose logs -f employee-service
docker compose logs -f frontend
docker compose logs -f mysql
docker compose logs -f kafka
```

### Application endpoints

| Component | URL |
|---|---|
| React Frontend | http://localhost:5173 |
| Spring Boot Backend | http://localhost:8080 |
| MySQL | localhost:3306 |
| Kafka External Listener | localhost:9094 |

### Stop the application

```powershell
docker compose down
```

To remove persistent volumes as well:

```powershell
docker compose down -v
```

**Warning:** Removing volumes deletes persisted database and Kafka data.

## 7. Implementation Status

| Component | Status |
|---|---|
| React frontend integration | Implemented |
| Employee creation UI | Implemented |
| Employee listing UI | Implemented |
| Spring Boot REST APIs | Core implementation completed |
| MySQL integration | Implemented |
| Kafka producer and consumer | Implemented |
| Transactional Outbox | Core implementation completed |
| Idempotent consumer | Core implementation verified |
| Frontend Docker container | Implemented |
| Backend Docker container | Implemented |
| Complete Docker Compose orchestration | Implemented |
| Advanced failure recovery testing | Pending |
| Observability enhancements | Pending |
| Automated end-to-end testing | Pending |
| Production deployment configuration | Future enhancement |

## 8. Future Enhancements

- Complete Outbox retry and recovery strategies.
- Test concurrent publisher instances.
- Complete consumer transaction rollback testing.
- Add comprehensive frontend validation.
- Improve frontend loading and error states.
- Introduce authentication and authorization.
- Add automated frontend and backend integration tests.
- Improve application observability and monitoring.
- Introduce production-oriented Docker configurations.
- Document architectural decisions and failure scenarios.

## 9. Engineering Objectives

This project is intended to demonstrate practical engineering capabilities across:

- Full-stack application development.
- REST API design and integration.
- Event-driven microservices.
- Transactional consistency.
- Idempotent message processing.
- Concurrency and failure handling.
- Containerization and orchestration.

The focus is on understanding implementation details, architectural trade-offs and reliability considerations while progressively evolving the application into a more complete engineering portfolio project.