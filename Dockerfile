FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM openjdk:21-jdk-slim

WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

RUN addgroup --gid 1000 appuser && \
    adduser --disabled-password --gecos "" --uid 1000 --gid 1000 appuser && \
    mkdir -p /app/uploads && \
    chown -R 1000:1000 /app && \
    chmod -R 700 /app/uploads

ENV SPRING_PROFILES_ACTIVE=prod

USER appuser
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
