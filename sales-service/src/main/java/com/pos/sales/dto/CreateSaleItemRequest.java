package com.pos.sales.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateSaleItemRequest(@NotNull Long productoId, @NotNull @Min(1) Integer cantidad) {
}
