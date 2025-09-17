# Use a JDK base image
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy Maven/Gradle build files
COPY pom.xml ./
COPY mvnw ./
COPY .mvn .mvn

# Download dependencies (caches layer)
RUN ./mvnw dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the app
RUN ./mvnw clean package -DskipTests

# Run the app
CMD ["java", "-jar", "target/hotel-booking-0.0.1-SNAPSHOT.jar"]

# Expose port
EXPOSE 8080
