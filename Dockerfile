# Etapa 1: Construir o projeto (Build com Gradle)
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY . .
# Dá permissão para o Render conseguir executar o gradlew
RUN chmod +x ./gradlew
# Roda o build ignorando os testes para ser mais rápido
RUN ./gradlew clean build -x test

# Etapa 2: Rodar o projeto
FROM eclipse-temurin:17-jre
WORKDIR /app
# O Gradle guarda o arquivo compilado na pasta build/libs/
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]