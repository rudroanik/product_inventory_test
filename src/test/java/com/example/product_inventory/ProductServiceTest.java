package com.example.product_inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService service;

    Product product;

    @BeforeEach
    void setup(){
        product = Product.builder()
                .id(1L)
                .name("Mobile")
                .sku("SKU-123")
                .price(100.0)
                .quantity(5)
                .build();
    }

    @Test
    void findProductBySku_successfulFind_returnsProduct() {
        when(productRepository.findBySku("SKU-123")).thenReturn(Optional.of(product));

        Product actual = service.findProductBySku("SKU-123");

        assertNotNull(actual);
        assertEquals("SKU-123", actual.getSku());
        assertEquals("Mobile", actual.getName());
    }

    @Test
    void findProductBySku_notFound_throwsProductNotFoundException() {
        when(productRepository.findBySku("MISSING")).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.findProductBySku("MISSING"));
    }

    @Test
    void restockProduct_success_updatesQuantityAndSaves() {

        when(productRepository.findBySku("SKU-123")).thenReturn(Optional.of(product));
        // simulate save returns same product (common repository behavior)
        when(productRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Product updated = service.restockProduct("SKU-123", 7);

        assertNotNull(updated);
        assertEquals(12, updated.getQuantity());
        assertEquals("SKU-123", updated.getSku());
    }

    @Test
    void restockProduct_notFound_throwsProductNotFoundException() {
        when(productRepository.findBySku("NOPE")).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.restockProduct("NOPE", 3));

    }

    @Test
    void restockProduct_negativeQuantity_throwsIllegalArgumentException() {

        assertThrows(IllegalArgumentException.class, () -> service.restockProduct("SKU-123", -5));
    }
}