# Postman Requests – MAGI Gateway API

Este documento describe cómo probar manualmente la API usando Postman.
El flujo es intencionalmente simple: primero se obtiene un token JWT y luego
se utiliza ese token para acceder a los endpoints protegidos.

---

## 1. Autenticación – Obtener token JWT

### Login COMMANDER
**Endpoint**
```bash
POST http://localhost:8080/api/auth/login
```

**Headers**


Content-Type: application/json


**Body (raw / JSON)**
```json
{
  "email": "misato@nerv.un",
  "password": "katsuragi2015"
}
```

Respuesta esperada (200 OK)
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "clearance": "COMMANDER",
  "pilotId": null,
  "expiresIn": 86400
}
```

Copiar el valor del campo token.
Este token se usará en todas las siguientes requests.

Login OPERATOR

Endpoint
```bash
POST http://localhost:8080/api/auth/login
```

Body
```json
{
"email": "ritsuko@nerv.un",
"password": "akagi2015"
}
```

Respuesta esperada

- clearance: OPERATOR
- pilotId: PILOT-003 

###  Uso del token JWT

Para todas las requests protegidas:
- Ir a la pestaña Authorization
- Type: Bearer Token
- Pegar el token obtenido en el login

### Consultar sincronización (GET)
   
COMMANDER – puede consultar cualquier piloto
```bash
GET http://localhost:8080/api/sync/PILOT-001
```

Authorization
```bash
Bearer <token_commander>
```

Respuesta esperada

- 200 OK
- Información de sincronización del piloto

OPERATOR – no permitido

Misma request anterior pero usando token_operator.

Respuesta esperada

- 403 Forbidden

Historial con paginación
```bash
GET http://localhost:8080/api/sync/history/PILOT-001?page=0&size=10
```

Authorization
```bash
Bearer <token_commander>
```

Respuesta esperada

- 200 OK
- Objeto paginado (content, totalElements, totalPages, etc.)

Acceso sin token
```bash
GET http://localhost:8080/api/sync/PILOT-001
```
Respuesta esperada

- 401 Unauthorized