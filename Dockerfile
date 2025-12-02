FROM eclipse-temurin:21-jre

WORKDIR /app

# copia el jar generado por maven
COPY target/pokedex-0.0.1-SNAPSHOT.jar app.jar
COPY wallet/ /app/wallet/


EXPOSE 8081

ENTRYPOINT ["java", "-Dspring.profiles.active=docker", "-jar", "app.jar"]
