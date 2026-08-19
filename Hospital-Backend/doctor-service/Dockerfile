FROM eclipse-temurin

# Set working directory inside container
WORKDIR /app

# Copy jar into working directory
COPY /target/doctor-service-0.0.1-SNAPSHOT.jar app.jar



# Expose port (example: 8080)
EXPOSE 8082

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]