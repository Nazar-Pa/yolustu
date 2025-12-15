# --- Stage 1: Build the application ---
FROM eclipse-temurin:17-jdk-jammy AS builder
WORKDIR /app
# Copy project files needed for the Maven build
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .
# Download dependencies first
RUN ./mvnw dependency:go-offline -B
# Copy the rest of the application source code
COPY src src
# Build the application into a single JAR file, skipping tests
RUN ./mvnw package -DskipTests

# --- Stage 2: Create the final runtime image ---
FROM eclipse-temurin:17-jre-jammy
# Set up a non-root user for security
RUN groupadd --system springboot && useradd --system --gid springboot springboot
USER springboot
# Expose the port Spring Boot runs on
EXPOSE 8080
# Copy the built JAR from the 'builder' stage
COPY --from=builder /app/target/yolustu-0.0.1-SNAPSHOT.jar app.jar
# Command to run the application
ENTRYPOINT ["java", "-jar", "/app.jar"]
