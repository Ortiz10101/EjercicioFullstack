package com.pos.sales.service;

import com.pos.sales.client.InventoryClient;
import com.pos.sales.dto.CreateSaleItemRequest;
import com.pos.sales.dto.CreateSaleRequest;
import com.pos.sales.dto.SaleResponse;
import com.pos.sales.entity.Sale;
import com.pos.sales.entity.SaleItem;
import com.pos.sales.exception.NotFoundException;
import com.pos.sales.repository.SaleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final InventoryClient inventoryClient;

    public SaleService(SaleRepository saleRepository, InventoryClient inventoryClient) {
        this.saleRepository = saleRepository;
        this.inventoryClient = inventoryClient;
    }

    @Transactional
    public SaleResponse create(CreateSaleRequest request, String authorization) {
        var sale = new Sale();
        var total = BigDecimal.ZERO;

        for (CreateSaleItemRequest itemRequest : request.items()) {
            var product = inventoryClient.findProduct(itemRequest.productoId(), authorization);
            inventoryClient.discountStock(itemRequest.productoId(), itemRequest.cantidad(), authorization);

            var subtotal = product.precio().multiply(BigDecimal.valueOf(itemRequest.cantidad()));
            var item = new SaleItem();
            item.setProductoId(product.id());
            item.setProductoNombre(product.nombre());
            item.setCantidad(itemRequest.cantidad());
            item.setPrecioUnitario(product.precio());
            item.setSubtotal(subtotal);

            sale.addItem(item);
            total = total.add(subtotal);
        }

        sale.setTotal(total);
        return SaleResponse.from(saleRepository.save(sale));
    }

    @Transactional(readOnly = true)
    public SaleResponse findById(Long id) {
        return saleRepository.findById(id)
                .map(SaleResponse::from)
                .orElseThrow(() -> new NotFoundException("Venta no encontrada."));
    }
}
