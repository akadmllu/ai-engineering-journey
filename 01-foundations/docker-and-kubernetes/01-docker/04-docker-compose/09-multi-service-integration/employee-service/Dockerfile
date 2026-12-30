# ==========================================
# Stage 1: Build the Spring Boot application
# ==========================================
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copy Maven configuration
COPY pom.xml .

# Download dependencies using BuildKit cache
RUN --mount=type=cache,target=/root/.m2/repository mvn dependency:go-offline

# Copy application source code
COPY src ./src

# Build executable JAR using cached dependencies
RUN --mount=type=cache,target=/root/.m2/repository mvn clean package -DskipTests

# ==========================================
# Stage 2: Run the application
# ==========================================
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy JAR from build stage
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]