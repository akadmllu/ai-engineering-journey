Completed so far
- HTTP and REST fundamentals
- REST endpoint design
- CRUD APIs
- Controller → Service → Repository architecture
- DTOs
- ResponseEntity
- JPA vs Hibernate vs Spring Data JPA
- H2 database
- @Entity, @Id, @GeneratedValue
- Replacing the manual ArrayList repository with JPA
- Bean validation
- Global exception handling
- MockMvc API tests

Remaining topics
1. REST API improvements
We should cover:
	1. Pagination
	   GET /products?page=0&size=10
	2. Sorting
	   GET /products?sort=price,asc
	3. Filtering and search
	   GET /products?name=laptop
	4. Consistent API response format
	5. Correct REST status codes and headers
	   - 201 Created
	   - Location header
	   - 204 No Content
	   - 400, 404, 409
	6. API versioning
	   /api/v1/products

2. JPA and database deeper concepts
	1. PostgreSQL/MySQL instead of H2
	2. Entity relationships:
	   - @OneToMany
	   - @ManyToOne
	   - @OneToOne
	   - @ManyToMany
	3. CascadeType
	4. Fetch types:
	   - Lazy
	   - Eager
	5. JPQL queries
	6. Native SQL queries
	7. Transactions using @Transactional
	8. N+1 query problem
	9. Database migrations:
	   - Flyway
	   - Liquibase

3. Spring Boot architecture and configuration
	1. Profiles:
	   - application-dev.properties
	   - application-prod.properties
	2. Environment variables
	3. Configuration using @ConfigurationProperties
	4. Logging with SLF4J
	5. Spring Boot Actuator
	6. Health checks and metrics
	7. Proper package and project structure

4. API security
	1. Authentication vs authorization
	2. Spring Security basics
	3. Password hashing
	4. Role-based access
	5. JWT authentication
	6. Securing endpoints
	7. CORS
	8. CSRF
	9. OAuth2/OpenID Connect — later

5. Testing
We have started this already. Remaining testing topics:
	1. More controller tests
	2. Service unit tests
	3. Mockito
	4. Repository tests
	5. Integration tests
	6. Testing validation and exception responses
	7. Testcontainers — later

6. API documentation
	1. Swagger/OpenAPI
	2. Documenting endpoints
	3. Request and response examples
	4. Testing APIs through Swagger UI

7. Production-ready REST APIs
	1. DTO mapping with MapStruct
	2. API error response design
	3. Logging and debugging
	4. Configuration separation
	5. Dockerizing the application
	6. Basic deployment concepts
	7. Monitoring and health checks

8. Other web-service technologies
	After REST is solid:
	1. SOAP concepts
	2. WSDL and XSD
	3. SOAP envelope and operations
	4. Apache CXF
	5. REST vs SOAP comparison
	6. FastAPI
	7. GraphQL/gRPC overview


Current JPA + Validation
        ↓
Pagination
        ↓
Sorting
        ↓
Filtering/Search
        ↓
Better response format and headers
        ↓
Relationships between entities
        ↓
JPQL and transactions
        ↓
Testing with Mockito
        ↓
Swagger/OpenAPI
        ↓
Spring Security + JWT
        ↓
Docker and production readiness
        ↓
SOAP / Apache CXF
        ↓
FastAPI