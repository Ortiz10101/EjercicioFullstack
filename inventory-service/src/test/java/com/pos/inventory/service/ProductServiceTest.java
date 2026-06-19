package com.pos.inventory.service;

import com.pos.inventory.dto.ProductRequest;
import com.pos.inventory.entity.Product;
import com.pos.inventory.exception.BusinessException;
import com.pos.inventory.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void createStoresProduct() {
        var request = new ProductRequest("SKU-1", "Mouse", "Mouse optico", "Electronica", BigDecimal.valueOf(199.90), 10);
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> {
            Product product = invocation.getArgument(0);
            product.setId(1L);
            return product;
        });

        var response = productService.create(request);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.nombre()).isEqualTo("Mouse");
        assertThat(response.stock()).isEqualTo(10);
    }

    @Test
    void discountStockFailsWhenStockIsInsufficient() {
        var product = new Product();
        product.setId(1L);
        product.setSku("SKU-1");
        product.setNombre("Mouse");
        product.setCategoria("Electronica");
        product.setPrecio(BigDecimal.TEN);
        product.setStock(1);
        product.setActivo(true);

        when(productRepository.findByIdAndActivoTrue(1L)).thenReturn(Optional.of(product));

        assertThatThrownBy(() -> productService.discountStock(1L, 2))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Stock insuficiente");
    }
}
