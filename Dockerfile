# -------- ETAPA 1: Construcción del JAR --------
FROM maven:3.8.8-amazoncorretto-17-debian AS builder
# Cambiamos aquí el tag al que sí existe
WORKDIR /app

# Copia solo el POM para cachear dependencias
COPY pom.xml .

# Descarga dependencias sin compilar aún el código
RUN mvn dependency:go-offline -B

# Copia el resto del código fuente
COPY src ./src

# Genera el JAR sin ejecutar pruebas
RUN mvn clean package -DskipTests

# -------- ETAPA 2: Imagen de producción (ligera) --------
FROM eclipse-temurin:17-jdk-jammy

# JDK 17 “distroless” para producción
WORKDIR /app

# Copiamos el JAR generado en la etapa anterior
COPY --from=builder /app/target/*.jar app.jar

# Exponemos el puerto 8080 (por defecto de Spring Boot)
EXPOSE 8080

# Variables de entorno para limitar memoria de la JVM (opcional)
ENV JAVA_OPTS="-Xms128m -Xmx512m"

# Punto de entrada: arranca el JAR
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]