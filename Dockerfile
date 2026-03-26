FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml /app/
RUN mvn dependency:go-offline

COPY src ./src
RUN mvn clean package -DskipTests

RUN ls -la /app/target

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /app/target/proyecto1-0.0.1-SNAPSHOT.jar /app/proyecto1.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/proyecto1.jar"]
