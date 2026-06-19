CREATE TABLE IF NOT EXISTS ventas (
    id BIGSERIAL PRIMARY KEY,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total NUMERIC(12, 2) NOT NULL,
    CONSTRAINT chk_ventas_total CHECK (total >= 0)
);

CREATE TABLE IF NOT EXISTS venta_detalles (
    id BIGSERIAL PRIMARY KEY,
    venta_id BIGINT NOT NULL,
    producto_id BIGINT NOT NULL,
    producto_nombre VARCHAR(120) NOT NULL,
    cantidad INTEGER NOT NULL,
    precio_unitario NUMERIC(12, 2) NOT NULL,
    subtotal NUMERIC(12, 2) NOT NULL,
    CONSTRAINT fk_venta_detalles_venta
        FOREIGN KEY (venta_id)
        REFERENCES ventas (id)
        ON DELETE CASCADE,
    CONSTRAINT chk_venta_detalles_cantidad CHECK (cantidad >= 1),
    CONSTRAINT chk_venta_detalles_precio CHECK (precio_unitario >= 0.01),
    CONSTRAINT chk_venta_detalles_subtotal CHECK (subtotal >= 0.01)
);

CREATE INDEX IF NOT EXISTS idx_ventas_fecha
    ON ventas (fecha);

CREATE INDEX IF NOT EXISTS idx_venta_detalles_venta_id
    ON venta_detalles (venta_id);

CREATE INDEX IF NOT EXISTS idx_venta_detalles_producto_id
    ON venta_detalles (producto_id);
