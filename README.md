# Peluquería Campillay González — Sistema de Microservicios

Sistema backend con arquitectura de microservicios desarrollado con Spring Boot 3.5 y Java 21.

---

## Tecnologías y Bibliotecas

| Biblioteca | Versión | Uso |
|---|---|---|
| Spring Boot | 3.5.14 | Framework principal |
| Spring Web | 3.5.14 | API REST |
| Spring Data JPA | 3.5.14 | Persistencia ORM |
| Spring Security | 3.5.14 | Autenticación y autorización |
| Spring Cloud Gateway MVC | 2025.0.2 | API Gateway con filtro JWT |
| Spring WebFlux | 3.5.14 | WebClient para comunicación entre servicios |
| jjwt | 0.12.3 | Generación y validación de tokens JWT |
| Springdoc OpenAPI (Swagger UI) | 2.3.0 | Documentación automática REST |
| Lombok | 1.18.x | Reducción de código boilerplate |
| MySQL Connector/J | 8.x | Driver para MySQL/MariaDB |
| JUnit 5 | 5.x | Pruebas unitarias |
| Mockito | 5.x | Mocks para pruebas unitarias |

---

## Arquitectura — 10 Microservicios + 1 Gateway

```
Puerto  Servicio               Base de Datos       Descripción
──────  ─────────────────────  ──────────────────  ─────────────────────────────────────
8080    api-gateway            —                   Enrutamiento + filtro JWT global
8081    servicio-auth          db_auth             Login, registro, generación JWT
8082    servicio-cliente       db_clientes         CRUD clientes, fichas, tipos de cliente
8083    servicio-empleado      db_empleados        CRUD empleados, cargos, estados
8084    servicio-gestion       db_gestion          Reservas + orquestación entre servicios
8085    servicio-pago          db_pagos            Registro y control de pagos
8086    servicio-servicio      db_servicios        Catálogo de servicios ofrecidos
8087    servicio-horario       db_horarios         Horarios de atención por empleado
8088    servicio-notificacion  db_notificaciones   Notificaciones y alertas de reservas
8089    servicio-inventario    db_inventario       Control de productos e insumos
8090    servicio-reporte       —                   Estadísticas y reportes del sistema
```

---

## Instalación y Ejecución

### Requisitos
- Java 21
- Maven 3.9+
- MySQL 8.x (o MariaDB 10.4+)
- MySQL corriendo en `localhost:3306`, usuario `root`, sin contraseña

### 1. Clonar el repositorio
```bash
git clone <url-del-repositorio>
```

### 2. Importar las bases de datos
Abrir phpMyAdmin o MySQL Workbench.

Antes de importar:
- Crear manualmente cada base de datos
- Entrar a la base correcta y luego usar `Importar`
- No importar los `.sql` dentro de `mysql`, porque las tablas quedarían en la base incorrecta

Bases requeridas:
```text
db_auth
db_clientes
db_empleados
db_servicios
db_pagos
db_gestion
db_horarios
db_notificaciones
db_inventario
```

Archivos a importar:
```
Base de datos que usamos en peluqueria/db_auth.sql
Base de datos que usamos en peluqueria/db_clientes.sql
Base de datos que usamos en peluqueria/db_empleados.sql
Base de datos que usamos en peluqueria/db_servicios.sql
Base de datos que usamos en peluqueria/db_pagos.sql
Base de datos que usamos en peluqueria/db_gestion.sql
Base de datos que usamos en peluqueria/db_horarios.sql
Base de datos que usamos en peluqueria/db_notificaciones.sql
Base de datos que usamos en peluqueria/db_inventario.sql
```

### 3. Levantar los microservicios (en terminales separadas)
```bash
# Si servicio-auth no trae mvnw/mvnw.cmd, copiar estos archivos desde servicio-cliente:
# Copy-Item ".\servicio-cliente\mvnw" ".\servicio-auth\mvnw" -Force
# Copy-Item ".\servicio-cliente\mvnw.cmd" ".\servicio-auth\mvnw.cmd" -Force
# Copy-Item ".\servicio-cliente\.mvn" ".\servicio-auth\.mvn" -Recurse -Force

cd servicio-auth          && .\mvnw.cmd spring-boot:run
cd servicio-cliente       && .\mvnw.cmd spring-boot:run
cd servicio-empleado      && .\mvnw.cmd spring-boot:run
cd servicio-servicio      && .\mvnw.cmd spring-boot:run
cd servicio-pago          && .\mvnw.cmd spring-boot:run
cd servicio-gestion       && .\mvnw.cmd spring-boot:run
cd servicio-horario       && .\mvnw.cmd spring-boot:run
cd servicio-notificacion  && .\mvnw.cmd spring-boot:run
cd servicio-inventario    && .\mvnw.cmd spring-boot:run
cd servicio-reporte       && .\mvnw.cmd spring-boot:run
cd api-gateway            && .\mvnw.cmd spring-boot:run
```

### 4. Login JWT de prueba

Usuarios de demostración verificados:

| Usuario | Password | Rol |
|---|---|---|
| `demoadmin999` | `demo123` | `ADMIN` |
| `demoempleado` | `empleado123` | `EMPLEADO` |
| `democliente` | `cliente123` | `CLIENTE` |

#### Login en Postman
```bash
POST http://localhost:8081/auth/login
Content-Type: application/json

{
  "username": "demoadmin999",
  "password": "demo123"
}
```

Respuesta esperada:
```json
{
  "token": "eyJ...",
  "username": "demoadmin999",
  "rol": "ADMIN"
}
```

#### Login por PowerShell
Si Postman da problemas con el body, este comando fue probado y funciona:
```powershell
Invoke-RestMethod -Uri 'http://localhost:8081/auth/login' `
  -Method Post `
  -ContentType 'application/json' `
  -Body '{"username":"demoadmin999","password":"demo123"}'
```

#### Usar el token en peticiones protegidas
```text
Authorization: Bearer eyJ...
```

#### Registrar un usuario nuevo
```bash
POST http://localhost:8081/auth/register
Content-Type: application/json

{
  "username": "nuevoadmin",
  "password": "admin123",
  "rol": "ADMIN"
}
```

#### Nota para Postman
- `auth/login` acepta solo `POST`
- En `Body` usar `raw` + `JSON`
- No envolver el JSON con comillas simples
- Un ejemplo incorrecto es:
```text
'{"username":"demoadmin999","password":"demo123"}'
```

---

## Roles del Sistema

| Rol | Acceso |
|---|---|
| `ADMIN` | Acceso total a todos los endpoints |
| `EMPLEADO` | Reservas, clientes, pagos, horarios |
| `CLIENTE` | Consulta de servicios y sus reservas |

### Permisos por microservicio y método HTTP

| Microservicio | GET | POST | PUT | DELETE |
|---|---|---|---|---|
| servicio-cliente | Libre | ADMIN, EMPLEADO | ADMIN, EMPLEADO | ADMIN |
| servicio-empleado | Libre | ADMIN | ADMIN | ADMIN |
| servicio-servicio | Libre | ADMIN | ADMIN | ADMIN |
| servicio-pago | ADMIN, EMPLEADO | ADMIN, EMPLEADO | ADMIN | ADMIN |
| servicio-gestion | ADMIN, EMPLEADO, CLIENTE | ADMIN, EMPLEADO, CLIENTE | ADMIN, EMPLEADO | ADMIN |

> Los endpoints GET de clientes, empleados y servicios son accesibles sin token para permitir comunicación interna entre microservicios.

---

## Rutas REST

### Autenticación — PÚBLICO (sin token requerido)
| Método | Ruta | Descripción |
|---|---|---|
| POST | `/auth/login` | Iniciar sesión, obtener token JWT |
| POST | `/auth/register` | Registrar nuevo usuario |

### Clientes
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/clientes` | Listar todos los clientes |
| GET | `/clientes/{id}` | Obtener cliente por ID |
| POST | `/clientes` | Crear nuevo cliente |
| PUT | `/clientes/{id}` | Actualizar cliente |
| DELETE | `/clientes/{id}` | Eliminar cliente |

### Empleados
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/empleados` | Listar todos los empleados |
| GET | `/empleados/{id}` | Obtener empleado por ID |
| POST | `/empleados` | Crear nuevo empleado |
| PUT | `/empleados/{id}` | Actualizar empleado |
| DELETE | `/empleados/{id}` | Eliminar empleado |

### Servicios del catálogo
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/servicios` | Listar todos los servicios |
| GET | `/servicios/{id}` | Obtener servicio por ID |
| POST | `/servicios` | Crear nuevo servicio |
| PUT | `/servicios/{id}` | Actualizar servicio |
| DELETE | `/servicios/{id}` | Eliminar servicio |

### Pagos
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/pagos` | Listar todos los pagos |
| GET | `/pagos/{id}` | Obtener pago por ID |
| POST | `/pagos` | Registrar nuevo pago |
| PUT | `/pagos/{id}` | Actualizar pago |
| DELETE | `/pagos/{id}` | Eliminar pago |

### Reservas
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/reservas` | Listar todas las reservas |
| GET | `/reservas/{id}` | Obtener reserva por ID |
| GET | `/reservas/{id}/detalle` | Detalle completo (cliente+empleado+servicio+pago) |
| POST | `/reservas` | Crear nueva reserva |
| PUT | `/reservas/{id}` | Actualizar reserva |
| DELETE | `/reservas/{id}` | Eliminar reserva |

### Horarios
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/horarios` | Listar todos los horarios |
| GET | `/horarios/{id}` | Obtener horario por ID |
| GET | `/horarios/empleado/{empleadoId}` | Horarios de un empleado |
| GET | `/horarios/disponibles` | Horarios disponibles |
| POST | `/horarios` | Crear horario |
| PUT | `/horarios/{id}` | Actualizar horario |
| DELETE | `/horarios/{id}` | Eliminar horario |

### Notificaciones
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/notificaciones` | Listar todas las notificaciones |
| GET | `/notificaciones/{id}` | Obtener por ID |
| GET | `/notificaciones/reserva/{reservaId}` | Notificaciones de una reserva |
| GET | `/notificaciones/pendientes` | Pendientes de envío |
| POST | `/notificaciones` | Crear notificación |
| PATCH | `/notificaciones/{id}/enviar` | Marcar como enviada |
| PUT | `/notificaciones/{id}` | Actualizar notificación |
| DELETE | `/notificaciones/{id}` | Eliminar notificación |

### Inventario
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/inventario` | Listar todos los productos |
| GET | `/inventario/{id}` | Obtener producto por ID |
| GET | `/inventario/bajo-stock` | Productos con stock bajo mínimo |
| POST | `/inventario` | Agregar producto |
| PUT | `/inventario/{id}` | Actualizar producto |
| DELETE | `/inventario/{id}` | Eliminar producto |

### Reportes
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/reportes/resumen` | Resumen: total reservas, pagos e ingresos |

---

## Rutas Swagger UI

| Microservicio | URL |
|---|---|
| servicio-auth | http://localhost:8081/swagger-ui.html |
| servicio-cliente | http://localhost:8082/swagger-ui/index.html |
| servicio-empleado | http://localhost:8083/swagger-ui/index.html |
| servicio-gestion | http://localhost:8084/swagger-ui/index.html |
| servicio-pago | http://localhost:8085/swagger-ui/index.html |
| servicio-servicio | http://localhost:8086/swagger-ui/index.html |
| servicio-horario | http://localhost:8087/swagger-ui.html |
| servicio-notificacion | http://localhost:8088/swagger-ui.html |
| servicio-inventario | http://localhost:8089/swagger-ui.html |
| servicio-reporte | http://localhost:8090/swagger-ui.html |

---

## Guion Rápido de Defensa

1. Levantar `servicio-auth` en `8081`
2. Levantar `api-gateway` en `8080`
3. Hacer login con `demoadmin999` y obtener token JWT
4. Pegar el token en Postman como `Bearer Token`
5. Probar un `GET` protegido por gateway
6. Probar un `POST`, `PUT` o `DELETE` con `ADMIN`
7. Hacer login con `demoempleado` o `democliente`
8. Mostrar que una ruta no permitida responde `403`

Ejemplo de prueba por gateway:
```http
GET http://localhost:8080/clientes
Authorization: Bearer eyJ...
```

---

## Pruebas Unitarias

JUnit 5 + Mockito con patrón **AAA** (Arrange, Act, Assert). Se prueban los 6 microservicios requeridos (60%).

```bash
cd servicio-cliente      && .\mvnw.cmd test   # ClienteServiceTest
cd servicio-empleado     && .\mvnw.cmd test   # EmpleadoServiceTest
cd servicio-servicio     && .\mvnw.cmd test   # ServicioPeluqueriaServiceTest
cd servicio-pago         && .\mvnw.cmd test   # PagoServiceTest
cd servicio-gestion      && .\mvnw.cmd test   # ReservaServiceTest (incluye mock WebClient)
cd servicio-auth         && .\mvnw.cmd test   # AuthServiceTest + JwtServiceTest
```

---

## Ejemplos de JSON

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
  "fechaReserva": "2026-07-10",
  "horaReserva": "16:00",
  "estadoReserva": "RESERVADA",
  "clienteId": 1,
  "empleadoId": 1,
  "servicioId": 1,
  "pagoId": 1,
  "observaciones": "Cliente solicita taper fade"
}
```

### Crear horario
```json
{
  "empleadoId": 1,
  "diaSemana": "LUNES",
  "horaInicio": "09:00",
  "horaFin": "18:00",
  "disponible": true
}
```

### Crear notificación
```json
{
  "reservaId": 1,
  "tipo": "CONFIRMACION",
  "mensaje": "Su reserva ha sido confirmada para el lunes a las 10:00",
  "fechaEnvio": "2026-07-09T18:00:00",
  "enviada": false
}
```

---

## Servicios disponibles en catálogo de prueba

| Servicio | Precio |
|---|---|
| Taper Fade | $7.000 |
| Corte con asesoría | $9.000 |
| Corte + barba | $15.000 |
| Corte a domicilio | $18.000 |
| Diseño | $2.000 |
| Cejas | $1.000 |

---

*Desarrollado por Campillay Gonzalez — 2026*
