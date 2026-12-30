# Stage 1: build
FROM eclipse-temurin:26-jdk AS build

WORKDIR /app

# Copy maven wrapper and project configuration
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

# Make Maven Wrapper executable
RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw dependency:go-offline

# Copy application source
COPY src/ ./src/

# Build Spring Boot application
RUN ./mvnw clean package -DskipTests

# Stage 2: Runtime
FROM eclipse-temurin:26-jre

WORKDIR /app

# Create non-root user
RUN groupadd --system appgroup && \
    useradd --system --gid appgroup appuser

# Copy executables JAR from build stage
COPY --from=build /app/target/*.jar app.jar

# Configure application
ENV SPRING_PROFILES_ACTIVE=prod

# Run as non-root user
USER appuser

EXPOSE 8080

ENTRYPOINT [ "java", "-jar", "app.jar" ]