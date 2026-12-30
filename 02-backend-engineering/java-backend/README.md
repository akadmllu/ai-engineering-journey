# Java Backend Engineering Roadmap

A consolidated roadmap for Spring, REST APIs, JPA/Hibernate, security,
testing and production-ready backend development.

> **Learning method:** Learn the concept → understand internals →
> implement → experiment/debug → answer interview questions. Mark a
> topic complete only after demonstrating understanding.

## 1. Learning Roadmap

|  \# | Learning Area            | Topics / Scope                                                                                                                   | Status                                               | Practical Workspace                 |
|----:|--------------------------|----------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------|-------------------------------------|
|   1 | REST APIs & Web Services | REST principles, HTTP methods, status codes, headers, idempotency, statelessness, resource-oriented URLs                         | Revision passed                                      | `rest-apis/spring-boot-rest-basics` |
|   2 | Spring Core              | IoC, DI, Beans, ApplicationContext, bean lifecycle, BeanPostProcessor, BeanFactoryPostProcessor, scopes, autowiring, AOP, events | In Progress                                          | `spring-core/`                      |
|   3 | Spring MVC               | Servlet fundamentals, DispatcherServlet, HandlerMapping, HandlerAdapter, filters, interceptors, exception handling               | Pending                                              | Future practical workspace          |
|   4 | Spring Boot              | Auto-configuration, starters, conditional configuration, properties, profiles, embedded server, Actuator                         | Pending                                              | `spring-boot/`                      |
|   5 | JPA & Spring Data JPA    | Entities, repositories, relationships, JPQL, Specifications, pagination, sorting, transactions                                   | Core practicals completed; advanced revision pending | `rest-apis/spring-boot-rest-basics` |
|   6 | Hibernate Internals      | Persistence context, entity states, dirty checking, flush/commit, proxies, fetching, N+1, caching, batching                      | Pending                                              | `spring-data-jpa/`                  |
|   7 | Spring Security          | Authentication, authorization, security filter chain, password encoding, JWT, method security                                    | Pending                                              | `spring-security/`                  |
|   8 | Testing                  | JUnit, Mockito, controller/service/repository tests, integration testing, Testcontainers                                         | Further practice pending                             | `testing/`                          |
|   9 | Production Readiness     | API documentation, migrations, logging, monitoring, performance, Docker and deployment integration                               | Pending                                              | Existing REST API project           |

## 2. REST APIs & Web Services

|  \# | Topic                  | Subtopics                                            | Status    |
|----:|------------------------|------------------------------------------------------|-----------|
|   1 | REST Fundamentals      | REST architectural style, web services, resources    | Completed |
|   2 | HTTP Methods           | GET, POST, PUT, PATCH, DELETE                        | Completed |
|   3 | Idempotency            | Safe methods, idempotent methods, PUT vs POST        | Completed |
|   4 | URL Parameters         | Path parameters, query parameters, filtering         | Completed |
|   5 | HTTP Status Codes      | 2xx, 3xx, 4xx, 5xx and common codes                  | Completed |
|   6 | HTTP Headers           | Content-Type, Accept                                 | Completed |
|   7 | Statelessness          | Request independence, client/server responsibilities | Completed |
|   8 | Resource-Oriented URLs | Nouns, resource identifiers, HTTP verb semantics     | Completed |

## 3. Spring Core

|  \# | Topic                    | Subtopics                                                        | Status                     |
|----:|--------------------------|------------------------------------------------------------------|----------------------------|
|   1 | Spring Fundamentals      | Spring Framework purpose, IoC container                          | Covered                    |
|   2 | Dependency Injection     | Constructor, setter and field injection                          | Covered                    |
|   3 | Spring Beans             | Bean registration, `@Component`, `@Service`, `@Repository`       | Introduced; Needs Revision |
|   4 | ApplicationContext       | BeanFactory vs ApplicationContext, container responsibilities    | Covered; Needs Revision    |
|   5 | Bean Metadata            | BeanDefinition vs bean instance                                  | Covered                    |
|   6 | Bean Lifecycle           | Instantiation, dependency injection, initialization, destruction | Practical Completed        |
|   7 | Lifecycle Annotations    | `@PostConstruct`, `@PreDestroy`                                  | Practical Completed        |
|   8 | BeanPostProcessor        | Before/after initialization, bean wrapping                       | Practical Completed        |
|   9 | BeanFactoryPostProcessor | Bean-definition metadata processing                              | Next                       |
|  10 | Bean Scopes              | Singleton, prototype, request, session and other web scopes      | Pending                    |
|  11 | Autowiring               | `@Autowired`, `@Qualifier`, `@Primary`                           | Pending                    |
|  12 | Circular Dependencies    | Causes, resolution, design implications                          | Pending                    |
|  13 | Spring AOP               | Advice, pointcuts, JDK proxies, CGLIB                            | Pending                    |
|  14 | Spring Events            | Application events and listeners                                 | Pending                    |
|  15 | Environment              | Properties, profiles, property sources                           | Pending                    |

## 4. Spring MVC & Spring Boot

|  \# | Topic                | Subtopics                                               | Status  |
|----:|----------------------|---------------------------------------------------------|---------|
|   1 | Servlet Fundamentals | Servlet lifecycle, servlet container, Tomcat            | Pending |
|   2 | Filters & Listeners  | Filter chain, servlet listeners                         | Pending |
|   3 | DispatcherServlet    | Front controller, request processing lifecycle          | Pending |
|   4 | Handler Resolution   | HandlerMapping, HandlerAdapter                          | Pending |
|   5 | Interceptors         | PreHandle, postHandle, afterCompletion                  | Pending |
|   6 | Exception Handling   | ControllerAdvice, exception resolvers                   | Pending |
|   7 | Spring Boot Starters | Starter dependencies and dependency management          | Pending |
|   8 | Auto-Configuration   | Auto-configuration mechanism and conditions             | Pending |
|   9 | Configuration        | Configuration properties, profiles, externalized config | Pending |
|  10 | Embedded Server      | Embedded Tomcat and application startup                 | Pending |
|  11 | Actuator             | Health checks, metrics and monitoring                   | Pending |

## 5. JPA, Spring Data JPA & Hibernate

|  \# | Topic                  | Subtopics                                                | Status                        |
|----:|------------------------|----------------------------------------------------------|-------------------------------|
|   1 | Entity Mapping         | Entities, identifiers, repositories                      | Practical Completed           |
|   2 | Entity Relationships   | One-to-Many, Many-to-One                                 | Practical Completed           |
|   3 | Relationship Ownership | Owning side, inverse side, mappedBy                      | Covered                       |
|   4 | Fetch Strategies       | Lazy vs Eager loading                                    | Covered; Internals Pending    |
|   5 | JPQL                   | Entity-oriented queries                                  | Practical Completed           |
|   6 | Specifications         | Dynamic query construction                               | Practical Completed           |
|   7 | Pagination & Sorting   | Page, Pageable, Sort                                     | Practical Completed           |
|   8 | Persistence Context    | First-level cache and managed entities                   | Introduced; Practical Pending |
|   9 | Entity States          | Transient, managed, detached, removed                    | Pending                       |
|  10 | Dirty Checking         | Snapshot tracking and automatic updates                  | Pending                       |
|  11 | Flush vs Commit        | Synchronizing persistence context and transaction commit | Pending                       |
|  12 | Hibernate Proxies      | Lazy proxy creation and initialization                   | Pending                       |
|  13 | N+1 Problem            | Detection, fetch join, EntityGraph, batch fetching       | Pending                       |
|  14 | Caching                | First-level and second-level cache                       | Pending                       |
|  15 | Performance            | JDBC batching, SQL analysis and tuning                   | Pending                       |
|  16 | Transactions           | Propagation, isolation and rollback rules                | Pending                       |

## 6. Spring Security

|  \# | Topic                 | Subtopics                                     | Status  |
|----:|-----------------------|-----------------------------------------------|---------|
|   1 | Security Fundamentals | Authentication vs authorization               | Pending |
|   2 | Security Architecture | SecurityFilterChain and filter flow           | Pending |
|   3 | Password Security     | PasswordEncoder and BCrypt                    | Pending |
|   4 | JWT                   | Token creation, validation and authentication | Pending |
|   5 | Authorization         | Roles, authorities and access rules           | Pending |
|   6 | Method Security       | Method-level authorization                    | Pending |

## 7. Testing & Production Readiness

|  \# | Topic                      | Subtopics                                         | Status                              |
|----:|----------------------------|---------------------------------------------------|-------------------------------------|
|   1 | JUnit 5                    | Test lifecycle, assertions, parameterized tests   | Further Practice                    |
|   2 | Mockito                    | Mocking, stubbing, verification, argument captors | Pending                             |
|   3 | Unit Testing               | Service and isolated component tests              | Pending                             |
|   4 | Web Layer Testing          | MockMvc and controller tests                      | Existing exposure; Further Practice |
|   5 | Integration Testing        | Spring context and database integration tests     | Pending                             |
|   6 | Testcontainers             | Containerized integration dependencies            | Pending                             |
|   7 | API Documentation          | Swagger / OpenAPI                                 | Pending                             |
|   8 | Database Migrations        | Flyway / Liquibase                                | Pending                             |
|   9 | Observability              | Logging, metrics, health checks and tracing       | Pending                             |
|  10 | Production Troubleshooting | Performance, failures and diagnostics             | Pending                             |

## 8. Practical Projects

|  \# | Project                            | Purpose                                                           | Current Status                                                                   | Next Improvements                                               |
|----:|------------------------------------|-------------------------------------------------------------------|----------------------------------------------------------------------------------|-----------------------------------------------------------------|
|   1 | `spring-boot-rest-basics`          | REST API with Spring Boot, validation, exception handling and JPA | CRUD, DTOs, validation, pagination, Specifications and relationships implemented | Hibernate internals, security, migrations and integration tests |
|   2 | `spring-core/annotation-config`    | Java-based Spring configuration                                   | Existing practical workspace                                                     | Review and extend examples                                      |
|   3 | `spring-core/dependency-injection` | Dependency injection and configuration styles                     | Existing practical workspace                                                     | Consolidate and revise examples                                 |
|   4 | `spring-core/spring-annotation`    | Spring annotation experiments                                     | Existing practical workspace                                                     | Extend annotation examples                                      |
|   5 | `spring-core/bean-lifecycle`       | Bean creation and lifecycle extension points                      | Lifecycle and BeanPostProcessor implemented                                      | BeanFactoryPostProcessor, scopes and proxy experiments          |

## 9. Current Directory Structure

Generated Maven `target/` folders are omitted because they are build
output.

``` text
java-backend/
├── README.md
├── projects/
│   └── README.md
├── rest-apis/
│   ├── README.md
│   ├── readme.txt
│   └── spring-boot-rest-basics/
│       ├── pom.xml
│       ├── Dockerfile
│       └── src/
│           ├── main/
│           │   ├── java/com/amit/rest/
│           │   │   ├── config/
│           │   │   ├── controller/
│           │   │   ├── dto/
│           │   │   ├── exception/
│           │   │   ├── model/
│           │   │   ├── repository/
│           │   │   ├── response/
│           │   │   ├── service/
│           │   │   └── specification/
│           │   └── resources/
│           └── test/java/com/amit/rest/
├── spring-boot/
│   └── README.md
├── spring-core/
│   ├── README.md
│   ├── annotation-config/
│   ├── bean-lifecycle/
│   │   ├── pom.xml
│   │   └── src/main/java/com/amit/springcore/
│   │       ├── BeanLifecycleApplication.java
│   │       ├── config/
│   │       │   └── MyBeanPostProcessor.java
│   │       └── service/
│   │           ├── LifecycleDemoService.java
│   │           └── LifecycleDependency.java
│   ├── dependency-injection/
│   └── spring-annotation/
├── spring-data-jpa/
│   └── README.md
├── spring-security/
│   └── README.md
└── testing/
    └── README.md
```

## 10. Recommended Learning Sequence

| Phase | Focus                                | Expected Outcome                                                                        |
|------:|--------------------------------------|-----------------------------------------------------------------------------------------|
|     1 | Spring Core                          | Explain container internals; implement lifecycle, scopes, dependency resolution and AOP |
|     2 | Spring MVC                           | Trace an HTTP request through DispatcherServlet and related components                  |
|     3 | Spring Boot                          | Explain auto-configuration and demonstrate profiles and configuration                   |
|     4 | JPA & Hibernate Internals            | Diagnose persistence-context, fetching and query-performance issues                     |
|     5 | Transactions & Database Optimization | Explain propagation/isolation and demonstrate transaction behavior                      |
|     6 | Spring Security                      | Implement authentication and authorization with JWT                                     |
|     7 | Testing                              | Write unit and integration tests, including database-backed tests                       |
|     8 | Production Readiness                 | Document, observe, troubleshoot and package a backend service                           |

## 11. Progress Status Definitions

| Status              | Meaning                                                                           |
|---------------------|-----------------------------------------------------------------------------------|
| Pending             | Not yet taught or implemented                                                     |
| Introduced          | Discussed, but understanding has not yet been demonstrated                        |
| Covered             | Taught and discussed; practical or revision may still be required                 |
| Practical Completed | Implementation performed and observed                                             |
| Completed           | Understanding demonstrated through explanation, exercises and interview questions |
| Needs Revision      | Previously studied but requires reinforcement                                     |

> A practical exercise does not automatically mark the entire subject
> complete. Update the tracker after assessments and practical
> demonstrations.

## 12. Next Learning Session

| Item               | Details                                                                                    |
|--------------------|--------------------------------------------------------------------------------------------|
| Current workspace  | `spring-core/bean-lifecycle`                                                               |
| Last completed     | BeanPostProcessor practical                                                                |
| Next topic         | BeanFactoryPostProcessor                                                                   |
| Next practical     | Implement BeanFactoryPostProcessor and compare its execution timing with BeanPostProcessor |
| Learning objective | Observe how Spring processes bean-definition metadata before regular bean instantiation    |

Continue from the existing projects. Do not restart completed REST API
or JPA practicals.
