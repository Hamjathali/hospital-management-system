FROM eclipse-temurin

# Set working directory inside container
WORKDIR /app

# Copy jar into working directory
COPY target/eureka-server-0.0.1-SNAPSHOT.jar app.jar



# Expose port (example: 8080)
EXPOSE 8761

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]