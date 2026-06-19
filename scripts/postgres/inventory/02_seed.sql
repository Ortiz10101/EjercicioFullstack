INSERT INTO productos (sku, nombre, descripcion, categoria, precio, stock, activo)
VALUES
    ('SKU-TECLADO-001', 'Teclado mecanico', 'Teclado mecanico compacto para punto de venta', 'Electronica', 850.00, 15, TRUE),
    ('SKU-MOUSE-001', 'Mouse optico', 'Mouse USB para terminal de venta', 'Electronica', 180.00, 30, TRUE),
    ('SKU-LECTOR-001', 'Lector de codigo de barras', 'Lector USB para escaneo de articulos', 'Perifericos', 1250.00, 8, TRUE)
ON CONFLICT (sku) DO NOTHING;
