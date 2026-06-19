CREATE TABLE IF NOT EXISTS productos (
    id BIGSERIAL PRIMARY KEY,
    sku VARCHAR(40) NOT NULL UNIQUE,
    nombre VARCHAR(120) NOT NULL,
    descripcion VARCHAR(255),
    categoria VARCHAR(80) NOT NULL,
    precio NUMERIC(12, 2) NOT NULL,
    stock INTEGER NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    creado_en TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_productos_precio CHECK (precio >= 0.01),
    CONSTRAINT chk_productos_stock CHECK (stock >= 0)
);

CREATE INDEX IF NOT EXISTS idx_productos_nombre
    ON productos (LOWER(nombre));

CREATE INDEX IF NOT EXISTS idx_productos_categoria
    ON productos (LOWER(categoria));

CREATE INDEX IF NOT EXISTS idx_productos_activo
    ON productos (activo);
