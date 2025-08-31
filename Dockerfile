FROM openjdk:8-jdk-alpine
EXPOSE 8080
WORKDIR /app
COPY target/advice-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]