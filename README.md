# MAGI Gateway (NERV) - Backend Assessment

## Overview
API REST para autenticación y consulta/registro de sincronización de pilotos, protegida con JWT y control de acceso por `clearance` (COMMANDER/OPERATOR).

## Stack
- Java 17
- Spring Boot 3
- Spring Web / Spring Security
- Spring Data JPA
- H2 (in-memory)
- SpringDoc OpenAPI (Swagger UI)
- JJWT

## Requisitos previos
- Java 17+
- Maven (o usar wrapper `mvnw`)

## Instalación y ejecución
```bash
# Clonar
git clone <URL_REPO>
cd magi-gateway

# Compilar
./mvnw clean install

# Ejecutar
./mvnw spring-boot:run
# o
java -jar target/magi-gateway-0.0.1-SNAPSHOT.jar
```

## URLs

API: http://localhost:8080

Swagger: http://localhost:8080/swagger-ui.html

H2 Console: http://localhost:8080/h2-console

##  Credenciales de prueba

- COMMANDER: misato@nerv.un / katsuragi2015

- OPERATOR: ritsuko@nerv.un / akagi2015 (acceso a PILOT-003)

## Ejemplos de Requests (curl)

 Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"email":"misato@nerv.un","password":"katsuragi2015"}'
```

 Consultar sincronización

```bash
curl -X GET http://localhost:8080/api/sync/PILOT-001 \
-H "Authorization: Bearer {token}"
```

 Registrar sincronización (COMMANDER only)

```bash
curl -X POST http://localhost:8080/api/sync/record \
-H "Authorization: Bearer {token}" \
-H "Content-Type: application/json" \
-d '{"pilotId":"PILOT-004","syncRate":78,"notes":"Test inicial"}'
```

## Estructura del proyecto

- config/: configuración de seguridad JWT y OpenAPI
- controller/: endpoints REST
- dto/: request/response DTOs
- entity/: entidades JPA
- repository/: acceso a datos
- service/: lógica de negocio
- security/: filtro JWT y provider
- exception/: excepciones y handler global

## Decisiones relevantes

- Seguridad stateless con JWT y claims clearance + pilotId.
- Restricción por rol: COMMANDER acceso total; OPERATOR solo a su piloto.
- H2 in-memory con datos iniciales vía data.sql.