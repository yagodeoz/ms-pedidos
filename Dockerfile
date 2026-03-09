FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY build/libs/*.jar app.jar

RUN mkdir -p /app/logs

EXPOSE 9898
EXPOSE 9090

ENTRYPOINT ["java", "-jar", "app.jar"]