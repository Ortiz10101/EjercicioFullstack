package com.pos.sales.dto;

import com.pos.sales.entity.SaleItem;

import java.math.BigDecimal;

public record SaleItemResponse(Long productoId, String productoNombre, Integer cantidad, BigDecimal precioUnitario, BigDecimal subtotal) {
    public static SaleItemResponse from(SaleItem item) {
        return new SaleItemResponse(item.getProductoId(), item.getProductoNombre(), item.getCantidad(), item.getPrecioUnitario(), item.getSubtotal());
    }
}
