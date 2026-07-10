# 1. Aşama: Maven ve Java 21 kullanarak projeyi derle
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Testleri GitHub Actions'da yaptığımız için burada zaman kaybetmeyip atlıyoruz
RUN mvn clean package -DskipTests

# 2. Aşama: Derlenen projeyi çalıştıracak hafif bir Java 21 ortamı kur
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
# İlk aşamada oluşan .jar dosyasını kopyala ve adını app.jar yap
COPY --from=build /app/target/*.jar app.jar
# Uygulamanın dışarıya açılacağı port
EXPOSE 8080
# Uygulamayı başlat
ENTRYPOINT ["java", "-jar", "app.jar"]