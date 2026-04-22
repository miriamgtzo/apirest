# -------- Stage 1: Build --------
FROM maven:3.9.9-eclipse-temurin-21-alpine AS build

WORKDIR /app

COPY pom.xml /app/pom.xml
COPY src/main/resources /app/src/main/resources
COPY src/main/kotlin /app/src/main/kotlin

RUN mvn clean package -DskipTests

# -------- Stage 2: Run --------
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY --from=build /app/target/apirest-0.0.1-SNAPSHOT.jar apirest-0.0.1-SNAPSHOT.jar

EXPOSE 3003

ENTRYPOINT ["java", "-jar", "/app/apirest-0.0.1-SNAPSHOT.jar"]