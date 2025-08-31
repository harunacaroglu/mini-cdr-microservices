FROM eclipse-temurin:21-jre-jammy

# Sadece uygulama JAR dosyasını kopyala
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Uygulamayı doğrudan başlatma komutu.
# Docker Compose'daki "depends_on" sayesinde diğer servislerin başlamasını bekleyecek.
ENTRYPOINT ["java", "-jar", "/app.jar"]
