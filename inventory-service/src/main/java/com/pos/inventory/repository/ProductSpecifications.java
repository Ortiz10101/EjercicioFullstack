package com.pos.inventory.repository;

import com.pos.inventory.entity.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public final class ProductSpecifications {

    private ProductSpecifications() {
    }

    public static Specification<Product> filtered(String nombre, String categoria, BigDecimal precioMin, BigDecimal precioMax, Integer stockMin) {
        return (root, query, cb) -> {
            var predicate = cb.equal(root.get("activo"), true);

            if (nombre != null && !nombre.isBlank()) {
                predicate = cb.and(predicate, cb.like(cb.lower(root.get("nombre")), "%" + nombre.toLowerCase() + "%"));
            }
            if (categoria != null && !categoria.isBlank()) {
                predicate = cb.and(predicate, cb.equal(cb.lower(root.get("categoria")), categoria.toLowerCase()));
            }
            if (precioMin != null) {
                predicate = cb.and(predicate, cb.greaterThanOrEqualTo(root.get("precio"), precioMin));
            }
            if (precioMax != null) {
                predicate = cb.and(predicate, cb.lessThanOrEqualTo(root.get("precio"), precioMax));
            }
            if (stockMin != null) {
                predicate = cb.and(predicate, cb.greaterThanOrEqualTo(root.get("stock"), stockMin));
            }

            return predicate;
        };
    }
}
