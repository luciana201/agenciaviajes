# Agencia de Viajes

Proyecto de Spring Boot para gestionar destinos turisticos y excursiones.

## Tecnologias usadas
- Java 21
- Spring Boot 3.x
- MySQL 8
- Thymeleaf
- Maven

## Como ejecutar

1. Tener Docker Desktop abierto
2. Ejecutar en la terminal:

docker compose up -d

.\mvnw spring-boot:run

3. Abrir en el navegador: http://localhost:8080/web/destinos

## Funcionalidades
- CRUD de destinos y excursiones
- Filtrar excursiones por precio, duracion y fechas
- Ver precio medio de excursiones por destino
- API REST en /api/destinos y /api/excursiones
