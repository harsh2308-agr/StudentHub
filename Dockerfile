# =================================
# STAGE 1: BUILD
# =================================
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy Maven configuration first
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

# Download dependencies
RUN chmod +x mvnw && ./mvnw dependency:go-offline

# Copy application source
COPY src ./src

# Build Spring Boot JAR
RUN ./mvnw clean package -DskipTests


# =================================
# STAGE 2: RUNTIME
# =================================
FROM eclipse-temurin:17-jre

WORKDIR /app

# Create a non-root user and group
RUN groupadd --system spring && \
    useradd --system --gid spring spring

# Copy application JAR
COPY --from=build /app/target/*.jar app.jar

# Give ownership to the non-root user
RUN chown -R spring:spring /app

# Switch from root to spring user
USER spring

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]