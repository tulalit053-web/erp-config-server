# Gunakan Java 17 yang ringan
FROM eclipse-temurin:17-jre-alpine

# Siapkan folder kerja di dalam container
WORKDIR /app

# Copy file jar. 
# PENTING: Ganti tulisan .jar di bawah jika versi di folder target/ Anda berbeda!
COPY target/erp-config-server-0.0.1-SNAPSHOT.jar app.jar

# Buka lubang port 8991
EXPOSE 8888

# Jalankan aplikasinya
ENTRYPOINT ["java", "-jar", "app.jar"]