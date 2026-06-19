package com.pos.sales.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class InventoryClient {

    private final RestClient restClient;

    public InventoryClient(RestClient.Builder builder, @Value("${inventory.base-url}") String inventoryBaseUrl) {
        this.restClient = builder.baseUrl(inventoryBaseUrl).build();
    }

    public ProductClientResponse findProduct(Long productId, String authorization) {
        return restClient.get()
                .uri("/api/productos/{id}", productId)
                .header("Authorization", authorization)
                .retrieve()
                .body(ProductClientResponse.class);
    }

    public void discountStock(Long productId, Integer cantidad, String authorization) {
        restClient.post()
                .uri("/api/productos/{id}/stock/descontar", productId)
                .header("Authorization", authorization)
                .body(new DiscountStockClientRequest(cantidad))
                .retrieve()
                .toBodilessEntity();
    }
}
