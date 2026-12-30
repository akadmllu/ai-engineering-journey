# AI Engineering Journey

A structured, hands-on engineering journey covering **Java Backend Development, Full-Stack Engineering, Distributed Systems, System Design, and AI Engineering**.

This repository documents practical implementations, technical concepts, coding exercises, architecture explorations, and projects built through progressive learning.

## Technical Domains

| Domain | Technologies and Focus Areas |
|---|---|
| Programming | Java, Python, JavaScript, TypeScript |
| Backend Engineering | Spring Boot, Spring Security, Spring Data JPA, FastAPI, REST APIs |
| Distributed Systems | Microservices, Apache Kafka, Event-Driven Architecture, Caching |
| Database Engineering | SQL, Oracle, PostgreSQL, MySQL, Redis |
| Frontend Engineering | HTML, CSS, JavaScript, React |
| System Design | LLD, HLD, Design Patterns, Scalability, Reliability |
| DevOps and Cloud | Docker, Kubernetes, CI/CD, Cloud, Linux |
| AI and Machine Learning | Machine Learning, Deep Learning, LLMs, RAG, Agentic AI |
| Production Engineering | Testing, Monitoring, Observability, MLOps, LLMOps |

## Featured Hands-on Projects

### 1. Employee Management – Full-Stack Event-Driven Application

[Explore Project](01-foundations/docker-and-kubernetes/01-docker/04-docker-compose/09-multi-service-integration/)

**Technologies:** Java 21, Spring Boot, React, TypeScript, MySQL, Apache Kafka, Docker, Docker Compose

A full-stack employee management application combining a React frontend with a Spring Boot backend and event-driven processing.

**Key implementations:**

- React and TypeScript frontend for employee management.
- Spring Boot REST APIs for employee creation and retrieval.
- MySQL database integration using Spring Data JPA.
- Apache Kafka producer and consumer integration.
- Transactional Outbox pattern for reliable event publishing.
- Idempotent consumer for duplicate event handling.
- Dockerfiles for frontend and backend services.
- Single Docker Compose configuration orchestrating the application and infrastructure.

### 2. Spring Boot REST API

[Explore Project](02-backend-engineering/java-backend/rest-apis/spring-boot-rest-basics/)

**Technologies:** Java, Spring Boot, Spring Data JPA

Practical implementation of backend REST API concepts, including:

- Layered application architecture.
- DTOs and entity mapping.
- Repository and service layers.
- Pagination and dynamic filtering.
- Exception handling.
- Automated testing.

### 3. Java Design Patterns

[Explore Project](09-system-design/lld/04-behavioral-patterns/strategy/strategy-core-java/)

**Technologies:** Java

Practical implementation of object-oriented design patterns, focusing on maintainable and extensible software design.

Current implementation includes the Strategy Pattern.

## Repository Structure

| Directory | Description |
|---|---|
| `00-roadmap-and-tracking/` | Learning roadmaps, milestones and progress tracking |
| `01-foundations/` | Java, Python, DSA, Git, Linux and software engineering fundamentals |
| `02-backend-engineering/` | Spring Boot, REST APIs, microservices, Kafka and distributed systems |
| `03-frontend-engineering/` | HTML, CSS, JavaScript, TypeScript and React |
| `04-database-and-data-engineering/` | SQL, databases and data engineering |
| `05-machine-learning/` | Machine learning fundamentals and algorithms |
| `06-deep-learning/` | Neural networks, CNNs, RNNs and Transformers |
| `07-generative-ai/` | LLMs, embeddings, prompt engineering and fine-tuning |
| `08-rag-and-agentic-ai/` | RAG, vector databases, agents and orchestration |
| `09-system-design/` | LLD, HLD and distributed architecture |
| `10-mlops-and-production/` | Docker, Kubernetes, cloud, CI/CD and production AI |
| `11-projects/` | Integrated engineering and AI projects |
| `12-interview-preparation/` | Technical interview preparation |
| `docs/` | Technical documentation and setup guides |

## Learning Methodology

Each learning track follows a progressive engineering approach:

1. Understand concepts from fundamentals to advanced levels.
2. Explore internal implementations and architectural decisions.
3. Practise through coding exercises.
4. Solve interview-oriented problems.
5. Build practical projects.
6. Document implementation decisions and lessons learned.
7. Revise and validate understanding through assessments.

## Engineering Focus

The long-term objective is to develop strong engineering capabilities across:

- Scalable Java backend applications.
- Event-driven and distributed architectures.
- Reliable microservices and REST APIs.
- Object-oriented design and system design.
- Full-stack application development.
- Production-oriented AI and LLM applications.

## Progress Tracking

The central learning roadmap is maintained in:

- `00-roadmap-and-tracking/master-roadmap.md`
- `00-roadmap-and-tracking/daily-study-tracker.md`
- `00-roadmap-and-tracking/weekly-progress.md`
- `00-roadmap-and-tracking/milestone-tracker.md`
- `00-roadmap-and-tracking/revision-tracker.md`
- `00-roadmap-and-tracking/interview-readiness.md`

Individual learning directories contain their respective curriculum, exercises and implementation documentation.

## Repository Philosophy

**Learn → Implement → Assess → Document → Revise → Build**

This repository is intended to serve as both an engineering learning workspace and a portfolio of practical implementations.