FROM eclipse-temurin:17-jre-alpine

WORKDIR /app
COPY target/SOA_Assignment_Animal_Microservice-1.0-SNAPSHOT.jar app.jar

EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
