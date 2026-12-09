package com.example.inventory.service;

import com.example.inventory.dto.ProductRequest;
import com.example.inventory.dto.ProductResponse;
import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream().map(this::toResponse).toList();
    }

    public Optional<ProductResponse> findById(Long id) {
        return productRepository.findById(id).map(this::toResponse);
    }

    public ProductResponse create(ProductRequest request) {
        Product product = new Product(request.sku(), request.name(), request.category(),
                request.price(), request.stock(), request.supplierId());
        return toResponse(productRepository.save(product));
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(p.getId(), p.getSku(), p.getName(), p.getCategory(),
                p.getPrice(), p.getStock(), p.getSupplierId());
    }
}
