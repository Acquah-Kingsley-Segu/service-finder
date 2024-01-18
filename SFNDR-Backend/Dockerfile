# Use an official OpenJDK runtime as a parent image
FROM openjdk:21-jdk-slim AS build

# Set the working directory in the container
WORKDIR /app

# Copy the Maven wrapper files and project files
COPY .mvn mvnw ./

# Copy the project files into the container
COPY pom.xml .

# Grant maven wrapper executable privilages & Download and install any dependencies specified in pom.xml
RUN chmod +x mvnw && ./mvnw dependency:go-offline

# Copy the application source code into the container
COPY src .

# Build the application
RUN ./mvnw package -DskipTests

FROM openjdk:21-jdk-slim

# Copy build artifact
COPY --from=build app/target/SFNDR-0.0.1-SNAPSHOT.jar app.jar

# Specify the command to run on container start
ENTRYPOINT ["java", "-jar", "/app.jar"]
