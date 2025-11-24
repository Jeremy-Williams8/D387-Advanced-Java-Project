# Use specific OpenJDK version that exists
FROM openjdk:17.0.2-jdk

# Set working directory in the container
WORKDIR /app

# Copy the packaged JAR file to the container
COPY target/D387_sample_code-0.0.2-SNAPSHOT.jar app.jar

# Expose the port the app runs on
EXPOSE 8080

# Run the JAR file
ENTRYPOINT ["java", "-jar", "app.jar"]