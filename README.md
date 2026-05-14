# Peluqueria Campillay Gonzalez 002D

Proyecto backend con arquitectura de microservicios desarrollado con Spring Boot y Maven.

## Microservicios

- `api-gateway`: punto de entrada para consumir el sistema
- `servicio-cliente`: administra clientes, tipo de cliente y ficha del cliente
- `servicio-empleado`: administra empleados
- `servicio-gestion`: administra reservas y valida datos consumiendo otros microservicios
- `servicio-pago`: administra pagos
- `servicio-servicio`: administra los servicios de la peluqueria

## Herramientas usadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Validation
- Spring Cloud Gateway MVC
- WebClient
- Maven
- MySQL / MariaDB
- phpMyAdmin
- Git y GitHub
- Postman

## Bases de datos y puertos

| Microservicio | Puerto | Base de datos |
| --- | --- | --- |
| api-gateway | 8080 | No aplica |
| servicio-cliente | 8082 | `db_clientes` |
| servicio-empleado | 8083 | `db_empleados` |
| servicio-gestion | 8084 | `db_gestion` |
| servicio-pago | 8085 | `db_pagos` |
| servicio-servicio | 8086 | `db_servicios` |

## Scripts SQL

Los scripts con datos de prueba se encuentran en:

- `Base de datos que usamos en peluqueria/db_clientes.sql`
- `Base de datos que usamos en peluqueria/db_empleados.sql`
- `Base de datos que usamos en peluqueria/db_gestion.sql`
- `Base de datos que usamos en peluqueria/db_pagos.sql`
- `Base de datos que usamos en peluqueria/db_servicios.sql`

## Estructura principal

Cada microservicio sigue una estructura base con:

- `controller`
- `model`
- `repository`
- `service`

En `servicio-gestion` ademas se incorporan:

- `config`
- `dto`
- `exception`

## Endpoints base

### servicio-cliente

- `GET /clientes`
- `GET /clientes/{id}`
- `POST /clientes`
- `PUT /clientes/{id}`
- `DELETE /clientes/{id}`

### servicio-empleado

- `GET /empleados`
- `GET /empleados/{id}`
- `POST /empleados`
- `PUT /empleados/{id}`
- `DELETE /empleados/{id}`

### servicio-servicio

- `GET /servicios`
- `GET /servicios/{id}`
- `POST /servicios`
- `PUT /servicios/{id}`
- `DELETE /servicios/{id}`

### servicio-pago

- `GET /pagos`
- `GET /pagos/{id}`
- `POST /pagos`
- `PUT /pagos/{id}`
- `DELETE /pagos/{id}`

### servicio-gestion

- `GET /reservas`
- `GET /reservas/{id}`
- `GET /reservas/{id}/detalle`
- `POST /reservas`
- `PUT /reservas/{id}`
- `DELETE /reservas/{id}`

## Pruebas sugeridas en Postman

1. Levantar `servicio-cliente`, `servicio-empleado`, `servicio-servicio` y `servicio-pago`
2. Probar `GET` por id en cada microservicio para confirmar que existan datos
3. Levantar `servicio-gestion`
4. Probar `GET /reservas`
5. Probar `GET /reservas/{id}/detalle` para validar la comunicacion entre microservicios
6. Levantar `api-gateway`
7. Repetir pruebas usando `http://localhost:8080/...`

## Datos de prueba

### Servicios de peluqueria

- Taper Fade: `7000`
- Corte de pelo con asesoria: `9000`
- Corte + barba: `15000`
- Corte a domicilio: `18000`
- Diseno: `2000`
- Cejas: `1000`

## Ejemplo de JSON

### Crear empleado

```json
{
  "run": "17.111.111-1",
  "nombres": "Diego",
  "apellidos": "Munoz",
  "telefono": "911111111",
  "cargo": "Barbero",
  "especialidad": "Fade",
  "estado": "ACTIVO"
}
```

### Crear servicio

```json
{
  "nombre": "Taper Fade",
  "descripcion": "Corte degradado moderno",
  "precio": 7000.00,
  "duracionMinutos": 45,
  "estado": "DISPONIBLE"
}
```

### Crear pago

```json
{
  "fechaPago": "2026-05-14T10:30:00",
  "monto": 7000.00,
  "metodoPago": "EFECTIVO",
  "estadoPago": "PAGADO",
  "referencia": "PAGO-001"
}
```

### Crear reserva

```json
{
  "fechaReserva": "2026-05-20",
  "horaReserva": "16:00",
  "estadoReserva": "RESERVADA",
  "clienteId": 1,
  "empleadoId": 1,
  "servicioId": 1,
  "pagoId": 1,
  "observaciones": "Cliente solicita taper fade"
}
```
## Ejecucion con Maven (Windows)

Nota: el wrapper de Maven (`mvnw.cmd`) esta dentro de cada microservicio (no existe en la raiz del repositorio).

### Ejecutar tests

En cada microservicio:
- `cd <microservicio>`
- `\.\mvnw.cmd clean test`

### Levantar servicios

En cada microservicio:
- `cd <microservicio>`
- `\.\mvnw.cmd spring-boot:run`

Orden sugerido:
1) servicio-cliente (8082)
2) servicio-empleado (8083)
3) servicio-servicio (8086)
4) servicio-pago (8085)
5) servicio-gestion (8084)
6) api-gateway (8080)

## Pruebas rapidas en Postman (via API Gateway)

Base URL: `http://localhost:8080`

- `GET /clientes`
- `GET /empleados`
- `GET /servicios`
- `GET /pagos`
- `GET /reservas`
- `GET /reservas/{id}/detalle` (valida comunicacion entre microservicios)

CRUD minimo (ejemplo empleados):
- `POST /empleados`
- `PUT /empleados/{id}`
- `DELETE /empleados/{id}`

