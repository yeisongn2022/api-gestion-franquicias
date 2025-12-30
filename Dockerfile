# Paso 1: Usamos una imagen base de Java 17 (ligera)
FROM eclipse-temurin:17-jdk-alpine

# Paso 2: Definimos el directorio de trabajo dentro del contenedor
WORKDIR /app

# Paso 3: Copiamos el archivo JAR generado por Maven al contenedor
# Nota: Asegúrate de que el nombre coincida con el de tu pom.xml
COPY target/api_franquicias-0.0.1-SNAPSHOT.jar app.jar

# Paso 4: Exponemos el puerto que configuramos en el yaml
EXPOSE 9090

# Paso 5: Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]