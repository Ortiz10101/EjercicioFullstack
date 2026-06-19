package com.pos.inventory.service;

import com.pos.inventory.dto.ProductRequest;
import com.pos.inventory.dto.ProductResponse;
import com.pos.inventory.entity.Product;
import com.pos.inventory.exception.BusinessException;
import com.pos.inventory.exception.NotFoundException;
import com.pos.inventory.repository.ProductRepository;
import com.pos.inventory.repository.ProductSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> search(String nombre, String categoria, BigDecimal precioMin, BigDecimal precioMax, Integer stockMin, Pageable pageable) {
        return productRepository.findAll(ProductSpecifications.filtered(nombre, categoria, precioMin, precioMax, stockMin), pageable)
                .map(ProductResponse::from);
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return ProductResponse.from(findActiveProduct(id));
    }

    @Transactional
    public ProductResponse create(ProductRequest request) {
        if (productRepository.existsBySku(request.sku())) {
            throw new BusinessException("Ya existe un producto con el SKU indicado.");
        }

        var product = new Product();
        applyRequest(product, request);
        return ProductResponse.from(productRepository.save(product));
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        if (productRepository.existsBySkuAndIdNot(request.sku(), id)) {
            throw new BusinessException("Ya existe otro producto con el SKU indicado.");
        }

        var product = findActiveProduct(id);
        applyRequest(product, request);
        return ProductResponse.from(productRepository.save(product));
    }

    @Transactional
    public void delete(Long id) {
        var product = findActiveProduct(id);
        product.setActivo(false);
        productRepository.save(product);
    }

    @Transactional
    public ProductResponse discountStock(Long id, Integer cantidad) {
        var product = findActiveProduct(id);
        if (product.getStock() < cantidad) {
            throw new BusinessException("Stock insuficiente para el producto " + product.getNombre());
        }

        product.setStock(product.getStock() - cantidad);
        return ProductResponse.from(productRepository.save(product));
    }

    private Product findActiveProduct(Long id) {
        return productRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado."));
    }

    private void applyRequest(Product product, ProductRequest request) {
        product.setSku(request.sku());
        product.setNombre(request.nombre());
        product.setDescripcion(request.descripcion());
        product.setCategoria(request.categoria());
        product.setPrecio(request.precio());
        product.setStock(request.stock());
    }
}
