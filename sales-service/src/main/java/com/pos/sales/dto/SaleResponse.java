package com.pos.sales.dto;

import com.pos.sales.entity.Sale;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record SaleResponse(Long id, LocalDateTime fecha, BigDecimal total, List<SaleItemResponse> items) {
    public static SaleResponse from(Sale sale) {
        return new SaleResponse(
                sale.getId(),
                sale.getFecha(),
                sale.getTotal(),
                sale.getItems().stream().map(SaleItemResponse::from).toList()
        );
    }
}
