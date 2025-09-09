# Use OpenJDK 17
FROM openjdk:17-jdk-alpine

# Copy built JAR file
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Run the application
ENTRYPOINT ["java", "-jar", "/app.jar"]
