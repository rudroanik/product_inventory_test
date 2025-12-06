package com.example.product_inventory;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product findProductBySku(String sku) {
        Optional<Product> product = productRepository.findBySku(sku);
        return product.orElseThrow(() -> new ProductNotFoundException(sku));
    }

    public Product restockProduct(String sku, int quantityToAdd) {
        if (quantityToAdd < 0) {
            throw new IllegalArgumentException("quantityToAdd must be non-negative");
        }
        Product product = findProductBySku(sku);
        int newQty = product.getQuantity() + quantityToAdd;
        product.setQuantity(newQty);
        return productRepository.save(product);
    }
}
