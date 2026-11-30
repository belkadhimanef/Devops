
# Use Java 17 to run our Spring Boot application
FROM eclipse-temurin:17-jre

# Set the working directory inside the container
WORKDIR /app

# Copy the generated Spring Boot JAR into the container
COPY target/backend-1.0.0.jar app.jar

# Document the port used by Spring Boot
EXPOSE 8080

# Start the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]

