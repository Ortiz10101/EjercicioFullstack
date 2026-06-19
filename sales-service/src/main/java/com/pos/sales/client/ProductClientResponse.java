package com.pos.sales.client;

import java.math.BigDecimal;

public record ProductClientResponse(Long id, String nombre, BigDecimal precio, Integer stock, Boolean activo) {
}
