# Etapa 1: compila o projeto com o Maven Wrapper
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw -q -B dependency:go-offline
COPY src src
RUN ./mvnw -q -B -DskipTests package

# Etapa 2: imagem final apenas com o Java de execucao e o .jar
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/api-livros-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
