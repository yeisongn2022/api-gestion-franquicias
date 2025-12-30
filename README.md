# API de Gestión de Franquicias (Reactiva)

Solución técnica desarrollada con **Spring Boot 4.0.1** y **MongoDB**, aplicando **Arquitectura Limpia** y programación reactiva.

## 🛠️ Tecnologías
- **Java 17** con Spring WebFlux.
- **MongoDB** (Persistencia reactiva).
- **Docker / Docker Compose**.
- **Terraform** (IaC - Carpeta Terraform/main.tf).
- **JUnit 5 / Mockito** (Pruebas unitarias).

## 🚀 Instalación y Ejecución
### Opción 1: Ejecución Local (Recomendada)
Para garantizar la correcta comunicación entre el entorno de desarrollo y la base de datos sin conflictos de red:
1. Levantar el contenedor de MongoDB manualmente:
   ```bash
   docker run -d --name mongo-local -p 27017:27017 mongo:latest
2. Ejecutar la aplicación desde el IDE (IntelliJ IDEA). El servidor iniciará en el puerto 9090.

📌 Endpoints Principales (Probados en Postman)
- POST localhost:9090/api/franquicias: Crear una nueva franquicia.
- POST localhost:9090/api/franquicias/{id}/sucursales: Añadir sucursal a una franquicia.
- POST localhost:9090/api/franquicias/{fid}/sucursales/{sid}/productos: Añadir producto a sucursal.
- GET localhost:9090/api/franquicias/{id}/productos/max-stock: (Punto 7 del Requerimiento) Retorna el producto con mayor stock por cada sucursal de una franquicia.
- PATCH localhost:9090/api/franquicias/{id}/nombre: Actualizar nombre de franquicia.
- PATCH .../productos/{nombre}/stock: Modificar stock de un producto.
   