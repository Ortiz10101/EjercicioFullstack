package com.pos.inventory.dto;

import com.pos.inventory.entity.Product;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String sku,
        String nombre,
        String descripcion,
        String categoria,
        BigDecimal precio,
        Integer stock,
        Boolean activo
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getNombre(),
                product.getDescripcion(),
                product.getCategoria(),
                product.getPrecio(),
                product.getStock(),
                product.getActivo()
        );
    }
}
