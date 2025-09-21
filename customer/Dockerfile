FROM openjdk:21

WORKDIR /app

COPY target/customer-0.0.1-SNAPSHOT.jar /app/customer-service.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "customer-service.jar"]
