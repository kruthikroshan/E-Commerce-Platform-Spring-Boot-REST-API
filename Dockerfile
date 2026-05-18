FROM maven:3.8.8-eclipse-temurin-17 AS build
WORKDIR /workspace

# Copy only Maven descriptor first for better caching
COPY pom.xml .
COPY src ./src

# Build the application
RUN mvn -B -DskipTests package

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

# Copy jar from the build stage (use wildcard to be resilient to name changes)
COPY --from=build /workspace/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
