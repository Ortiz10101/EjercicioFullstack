# Colecciones Postman

Importa estos archivos en Postman:

- `pos-local.postman_environment.json`
- `auth-service.postman_collection.json`
- `inventory-service.postman_collection.json`
- `sales-service.postman_collection.json`

Flujo recomendado:

1. Selecciona el environment `POS Local`.
2. Ejecuta `POS - Auth Service / Login`.
3. El script de la peticion guardara automaticamente el `token` en el environment.
4. Ejecuta las peticiones de inventario y ventas.

Si copias el token manualmente, pegalo sin comillas y sin la palabra `Bearer`.

Puertos esperados:

- `auth-service`: `http://localhost:8081`
- `inventory-service`: `http://localhost:8082`
- `sales-service`: `http://localhost:8083`
