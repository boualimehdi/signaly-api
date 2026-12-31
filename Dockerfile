# syntax=docker/dockerfile:1

# Build: compile the project and split the jar into layers
FROM eclipse-temurin:25-jdk AS build
WORKDIR /build
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY core/ core/
COPY persistence/ persistence/
COPY rest-api/ rest-api/
COPY application/ application/
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B -ntp -T 1C package
RUN cp application/target/application-*.jar application.jar \
    && java -Djarmode=tools -jar application.jar extract --layers --destination extracted

# Runtime: JRE only, non-root user
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system --uid 10001 --no-create-home signaly

# From the least to the most frequently changed layer
COPY --from=build /build/extracted/dependencies/ ./
COPY --from=build /build/extracted/spring-boot-loader/ ./
COPY --from=build /build/extracted/snapshot-dependencies/ ./
COPY --from=build /build/extracted/application/ ./

USER 10001
# DB_URL, DB_USERNAME, DB_PASSWORD and KEYCLOAK_ISSUER_URI must be provided at runtime
ENV SPRING_PROFILES_ACTIVE=prod
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "application.jar"]
