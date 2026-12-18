FROM maven:3.9.6-eclipse-temurin-21 AS buildstage 

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

RUN useradd -r -s /bin/false appuser && mkdir -p /tmp/consumerservice/resumenes && chown -R appuser:appuser /app /tmp/consumerservice

COPY --from=buildstage --chown=appuser:appuser /app/target/consumerservice-0.0.1-SNAPSHOT.jar /app/app.jar

USER appuser

EXPOSE 8003

ENTRYPOINT ["java", "-jar", "/app/app.jar"]