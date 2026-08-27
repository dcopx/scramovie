# Stage 1: Build
FROM gradle:8.10-jdk21 AS build
WORKDIR /app
COPY . .
RUN ./gradlew build --no-daemon -x test

# Stage 2: Runtime
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
