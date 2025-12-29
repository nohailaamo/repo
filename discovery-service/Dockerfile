FROM openjdk:26-ea-trixie
WORKDIR /app
COPY target/discovery-service-0.0.1-SNAPSHOT.jar app.jar
LABEL authors="HP"
ENTRYPOINT ["java" ,"jar","app.jar"]