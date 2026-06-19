# Punto de Venta Centralizado

Solucion de microservicios para un punto de venta centralizado. El sistema separa autenticacion, inventario y ventas, manteniendo cada responsabilidad en un servicio independiente construido con Java y Spring Boot.

## Arquitectura

```mermaid
flowchart LR
    A[Angular / Cliente REST] --> B[Auth Service :8081]
    A --> C[Inventory Service :8082]
    A --> D[Sales Service :8083]

    B --> DB1[(PostgreSQL auth_db)]
    C --> DB2[(PostgreSQL inventory_db)]
    D --> DB3[(PostgreSQL sales_db)]

```

## Microservicios

- `auth-service`: inicio de sesion y emision de JWT.
- `inventory-service`: CRUD completo de productos, validaciones, filtros, paginacion y descuento de stock.
- `sales-service`: registro de ventas y comunicacion con inventario para validar y descontar existencias.

## Estructura por capas

Cada microservicio separa sus clases por responsabilidad:

```text
src/main/java/com/pos/<servicio>/
├── client/        # Clientes HTTP hacia otros microservicios, cuando aplica
├── config/        # Configuracion tecnica
├── controller/    # Controladores REST
├── dto/           # Objetos de entrada y salida de la API
├── entity/        # Entidades JPA
├── exception/     # Excepciones y manejador global de errores
├── repository/    # Repositorios Spring Data JPA
├── security/      # Configuracion y filtros JWT
└── service/       # Logica de negocio
```

## Tecnologias

- Java 21
- Spring Boot 3.3
- Spring Web
- Spring Data JPA
- Spring Security
- Bean Validation
- PostgreSQL
- H2 para pruebas
- Maven multi-modulo
- JUnit 5 y Mockito

## Ejecucion

Desde la raiz:

```bash
mvn clean test
```

## Base de datos PostgreSQL

Los scripts SQL estan en `scripts/postgres`:

- `00_create_databases.sql`: crea `auth_db`, `inventory_db` y `sales_db`.
- `auth/01_schema.sql` y `auth/02_seed.sql`: crean usuarios e insertan `admin/admin123`.
- `inventory/01_schema.sql` y `inventory/02_seed.sql`: crean productos y datos iniciales.
- `sales/01_schema.sql`: crea ventas y detalle de ventas.

Ejecucion sugerida:

```bash
psql -U postgres -d postgres -f scripts/postgres/00_create_databases.sql
psql -U postgres -d auth_db -f scripts/postgres/auth/01_schema.sql
psql -U postgres -d auth_db -f scripts/postgres/auth/02_seed.sql
psql -U postgres -d inventory_db -f scripts/postgres/inventory/01_schema.sql
psql -U postgres -d inventory_db -f scripts/postgres/inventory/02_seed.sql
psql -U postgres -d sales_db -f scripts/postgres/sales/01_schema.sql
```

## Colecciones Postman

Las colecciones para probar los microservicios estan en `postman`:

- `auth-service.postman_collection.json`
- `inventory-service.postman_collection.json`
- `sales-service.postman_collection.json`
- `pos-local.postman_environment.json`

Importa primero el environment `POS Local`, ejecuta el login y usa el token generado para las peticiones protegidas.

Para levantar cada servicio:

```bash
mvn -pl auth-service spring-boot:run
mvn -pl inventory-service spring-boot:run
mvn -pl sales-service spring-boot:run
```

## Endpoints principales

### Auth Service

| Metodo | Endpoint | Descripcion |
| --- | --- | --- |
| POST | `/api/auth/login` | Devuelve un token JWT |

Credenciales iniciales:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

### Inventory Service

| Metodo | Endpoint | Descripcion |
| --- | --- | --- |
| GET | `/api/productos` | Lista productos con filtros y paginacion |
| GET | `/api/productos/{id}` | Consulta un producto |
| POST | `/api/productos` | Crea un producto |
| PUT | `/api/productos/{id}` | Actualiza un producto |
| DELETE | `/api/productos/{id}` | Elimina logicamente un producto |
| POST | `/api/productos/{id}/stock/descontar` | Descuenta stock |

Filtros disponibles:

```http
GET /api/productos?nombre=mouse&categoria=electronica&stockMin=1&page=0&size=10
```

### Sales Service

| Metodo | Endpoint | Descripcion |
| --- | --- | --- |
| POST | `/api/ventas` | Registra una venta y descuenta inventario |
| GET | `/api/ventas/{id}` | Consulta una venta |

Ejemplo:

```json
{
  "items": [
    {
      "productoId": 1,
      "cantidad": 2
    }
  ]
}
```

## Seguridad

`auth-service` emite el JWT. `inventory-service` y `sales-service` validan el token recibido en el header:

```http
Authorization: Bearer <token>
```

Para desarrollo, los tres servicios comparten `jwt.secret` mediante `application.properties`. En produccion debe moverse a variables de entorno o un gestor de secretos.
