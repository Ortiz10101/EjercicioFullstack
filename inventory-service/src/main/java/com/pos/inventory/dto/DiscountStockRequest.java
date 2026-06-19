package com.pos.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record DiscountStockRequest(@NotNull @Min(1) Integer cantidad) {
}
