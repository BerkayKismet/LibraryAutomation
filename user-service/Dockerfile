FROM maven:3.9.6-eclipse-temurin-17-jdk-alpine AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17.0.13_7-jre-alpine
WORKDIR /app
COPY --from=build /app/target/user-service-1.0-SNAPSHOT.jar app.jar
RUN addgroup -S spring && adduser -S spring -G spring \
    && chown -R spring:spring /app
USER spring:spring
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"] 