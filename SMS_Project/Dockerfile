FROM openjdk:11-jdk-slim

WORKDIR /app

COPY target/student-management-system-1.0-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
