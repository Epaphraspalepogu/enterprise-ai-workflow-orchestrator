FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml ./
COPY platform ./platform
RUN mvn -pl platform/workflow-definition-service -am -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /workspace/platform/workflow-definition-service/target/*.jar /app/service.jar
RUN addgroup --system orchestrator && adduser --system --ingroup orchestrator orchestrator
USER orchestrator
EXPOSE 8081
HEALTHCHECK --interval=30s --timeout=5s --start-period=25s --retries=3 CMD wget -qO- http://localhost:8081/actuator/health || exit 1
ENTRYPOINT ["java", "-jar", "/app/service.jar"]