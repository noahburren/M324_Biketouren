# syntax=docker/dockerfile:1

# ---------- Stage 1: Build ----------
# JDK-Image nur zum Bauen. Maven kommt über den Maven-Wrapper (gleiche Version wie lokal).
FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace

# Zuerst nur Wrapper und pom.xml kopieren, damit der Dependency-Layer
# gecacht bleibt, solange sich die pom.xml nicht ändert.
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN chmod +x mvnw
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B -q dependency:go-offline

# Quellcode kopieren und das ausführbare JAR bauen.
# Tests laufen in der CI über "mvn verify", darum hier -DskipTests.
COPY src src
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B -q package -DskipTests \
 && cp target/*.jar app.jar

# ---------- Stage 2: Runtime ----------
# Schlankes JRE-Image ohne Build-Werkzeuge und Quellcode.
FROM eclipse-temurin:21-jre
WORKDIR /app

# Nicht als root laufen.
RUN groupadd --system app && useradd --system --gid app --no-create-home app

COPY --from=build --chown=app:app /workspace/app.jar app.jar
USER app

EXPOSE 8081

# Datenbank-Zugang kommt zur Laufzeit per Umgebungsvariablen (z.B. aus Docker Compose):
#   BIKE_DB_HOST, BIKE_DB_PORT, BIKE_DB_NAME, BIKE_DB_USER, BIKE_DB_PASSWORD (siehe Code/.env.example)
# Ohne PostgreSQL startet der Service mit SPRING_PROFILES_ACTIVE=setup (In-Memory-H2).
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75"

HEALTHCHECK --interval=15s --timeout=3s --start-period=40s --retries=3 \
  CMD wget -qO- http://localhost:8081/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
