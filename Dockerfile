#ETAPA 1: CONSTRUCCION DEL JAR
#Dockerfile esta dividido en dos etapas
FROM maven:3.8.5-openjdk-17 AS build

WORKDIR /app


COPY pom.xml ./
RUN mvn dependency:go-offline

COPY src ./src
RUN mvn clean package -DskipTests

RUN ls -la /app/target

#ETAPA 2: Constriccion de la imagen final
FROM openjdk:17-jdk-alpine

WORKDIR /app

COPY --from=build /app/target/SInventarioTi-0.0.1-SNAPSHOT.jar /app/SInventarioTi.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "/app/SInventarioTi.jar"]

