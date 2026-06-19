# Scripts PostgreSQL

Ejecuta primero `00_create_databases.sql` conectado a la base administrativa de PostgreSQL, por ejemplo `postgres`.

```bash
psql -U postgres -d postgres -f scripts/postgres/00_create_databases.sql
```

Despues ejecuta cada schema en su base correspondiente:

```bash
psql -U postgres -d auth_db -f scripts/postgres/auth/01_schema.sql
psql -U postgres -d auth_db -f scripts/postgres/auth/02_seed.sql

psql -U postgres -d inventory_db -f scripts/postgres/inventory/01_schema.sql
psql -U postgres -d inventory_db -f scripts/postgres/inventory/02_seed.sql

psql -U postgres -d sales_db -f scripts/postgres/sales/01_schema.sql
```

Credenciales iniciales:

- Usuario: `admin`
- Contrasena: `admin123`
