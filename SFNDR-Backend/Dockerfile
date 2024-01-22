# Use an official Maven as a parent imager
FROM maven:3.9.0-eclipse-temurin-17 AS build

# Create working directory
WORKDIR /app/

# Copy from local to container
COPY . /app/

# Build the project
RUN mvn clean package -DskipTests

# Use an official Java runtime as a parent image
FROM eclipse-temurin:17-jdk

# Copy artifact from the build stage
COPY --from=build app/target/SFNDR-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

# Specify the command to run on container start
ENTRYPOINT ["java", "-jar", "app.jar"]
