# Genera Stage 1 build para una aplicación java usando la imagen de maven
# imagen de maven  3.10.0 eclipse-temurin 17
FROM maven:3.10.0-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src src
RUN mvn clean install -DskipTests



# Genera Stage 2 run para arrancar la aplicación compilada en el stage 1
# Entrypoint con opción skip tests
FROM eclipse-temurin:17-jre-alpine AS runtime
WORKDIR /app
RUN addgroup -g 1001 -S spring && \
    adduser -u 1001 -S spring
USER spring
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Dspring.profiles.active=docker","-jar", "app.jar"]