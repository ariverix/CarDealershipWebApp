# JRE 21 on Alpine
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Security: non-root user
RUN addgroup -S javauser && adduser -S javauser -G javauser

ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

RUN chown javauser:javauser /app/app.jar
USER javauser

# gRPC port 9090, HTTP port 8081
EXPOSE 9090 8081

ENTRYPOINT ["java", "-jar", "app.jar"]
