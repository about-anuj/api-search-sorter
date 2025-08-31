# Use Temurin JDK with Debian base (more stable than Alpine for Maven builds)
FROM eclipse-temurin:20-jdk as build

WORKDIR /app

# Install Maven wrapper dependencies
COPY pom.xml mvnw ./
COPY .mvn .mvn

# Force Maven to always check remote (-U) to avoid corrupted jars
RUN ./mvnw dependency:go-offline -B -U

# Copy project sources
COPY src ./src

# Build the application
RUN ./mvnw clean package -DskipTests

# --- Runtime Stage ---
FROM eclipse-temurin:20-jre

WORKDIR /app

# Copy only the built jar from the build stage
COPY --from=build /app/target/assesment-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]
