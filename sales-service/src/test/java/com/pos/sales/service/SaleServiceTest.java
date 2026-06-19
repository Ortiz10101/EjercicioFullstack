package com.pos.sales.service;

import com.pos.sales.dto.CreateSaleItemRequest;
import com.pos.sales.dto.CreateSaleRequest;
import com.pos.sales.entity.Sale;
import com.pos.sales.client.InventoryClient;
import com.pos.sales.client.ProductClientResponse;
import com.pos.sales.repository.SaleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SaleServiceTest {

    @Mock
    private SaleRepository saleRepository;

    @Mock
    private InventoryClient inventoryClient;

    @InjectMocks
    private SaleService saleService;

    @Test
    void createCalculatesTotal() {
        when(inventoryClient.findProduct(1L, "Bearer token"))
                .thenReturn(new ProductClientResponse(1L, "Teclado", BigDecimal.valueOf(250), 5, true));
        when(saleRepository.save(any(Sale.class))).thenAnswer(invocation -> {
            Sale sale = invocation.getArgument(0);
            sale.setId(10L);
            return sale;
        });

        var request = new CreateSaleRequest(List.of(new CreateSaleItemRequest(1L, 2)));
        var response = saleService.create(request, "Bearer token");

        assertThat(response.id()).isEqualTo(10L);
        assertThat(response.total()).isEqualByComparingTo("500");
        assertThat(response.items()).hasSize(1);
    }
}
