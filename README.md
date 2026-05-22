# Agencia de Viajes - Spring Boot

Aplicacion CRUD con Spring Boot, JPA y Thymeleaf.

## Tecnologias
- Java 21
- Spring Boot 3.x
- Spring Data JPA + Hibernate
- MySQL 8 (Docker)
- Thymeleaf
- Lombok
- Maven

## Como ejecutar

1. Levantar la base de datos:
```bash
docker compose up -d
```

2. Ejecutar la aplicacion:
```bash
.\mvnw spring-boot:run
```

## Acceder
- Web: http://localhost:8080/web/destinos
- API: http://localhost:8080/api/destinos

## API REST
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| GET | /api/destinos | Listar destinos |
| POST | /api/destinos | Crear destino |
| PUT | /api/destinos/{id} | Actualizar destino |
| DELETE | /api/destinos/{id} | Borrar destino |
| GET | /api/excursiones | Listar excursiones |
| POST | /api/excursiones | Crear excursion |
| PUT | /api/excursiones/{id} | Actualizar excursion |
| DELETE | /api/excursiones/{id} | Borrar excursion |
