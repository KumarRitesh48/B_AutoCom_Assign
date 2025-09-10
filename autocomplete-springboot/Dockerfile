# Step 1: Build the Spring Boot JAR using Maven
FROM maven:3.8.4-openjdk-17-slim AS build
WORKDIR /app

# Copy pom.xml and source code
COPY . .

# Build the application JAR (skip tests for faster build)
RUN mvn clean package -DskipTests

# Step 2: Run the app with a lightweight JDK
FROM openjdk:17-jdk-alpine
WORKDIR /app

# Copy the JAR file from the build stage
COPY --from=build /app/target/*.jar app.jar

# Expose the application port
EXPOSE 9090

# Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]