package com.pos.inventory.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank @Size(max = 40) String sku,
        @NotBlank @Size(max = 120) String nombre,
        @Size(max = 255) String descripcion,
        @NotBlank @Size(max = 80) String categoria,
        @NotNull @DecimalMin(value = "0.01") BigDecimal precio,
        @NotNull @Min(0) Integer stock
) {
}
