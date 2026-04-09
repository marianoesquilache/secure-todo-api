# 1. Usamos la imagen oficial de Java 21, que es el requisito del reto
FROM eclipse-temurin:21-jdk-alpine
# 2. Creamos una carpeta dentro de Docker donde vivirá nuestra app
WORKDIR /app

# 3. Copiamos el archivo "cocinado" (.jar) que generará Maven más adelante
# La carpeta 'target' es donde Maven guarda el resultado de la compilación
COPY target/*.jar app.jar

# 4. El comando para arrancar nuestra aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]