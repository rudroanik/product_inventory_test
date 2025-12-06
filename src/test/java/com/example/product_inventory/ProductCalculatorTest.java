package com.example.product_inventory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductCalculatorTest {

    private final ProductCalculator calculator = new ProductCalculator();

    @Test
    void calculateDiscountedPrice_zeroPercentDiscount_returnsOriginalPrice() {
        double original = 100.0;
        double result = calculator.calculateDiscountedPrice(original, 0.0);
        assertEquals(100.0, result, 1e-9);
    }

    @Test
    void calculateDiscountedPrice_fiftyPercentDiscount_returnsHalf() {
        double original = 200.0;
        double result = calculator.calculateDiscountedPrice(original, 50.0);
        assertEquals(100.0, result, 1e-9);
    }

    @Test
    void calculateDiscountedPrice_fullHundredPercentDiscount_returnsZero() {
        double original = 49.99;
        double result = calculator.calculateDiscountedPrice(original, 100.0);
        assertEquals(0.0, result, 1e-9);
    }

    @Test
    void isQuantitySufficient_sufficientStock_returnsTrue() {
        assertTrue(calculator.isQuantitySufficient(10, 5));
        assertTrue(calculator.isQuantitySufficient(5, 5)); // equal is sufficient
    }

    @Test
    void isQuantitySufficient_insufficientStock_returnsFalse() {
        assertFalse(calculator.isQuantitySufficient(3, 4));
    }

    @Test
    void calculateDiscountedPrice_invalidArguments_throwException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateDiscountedPrice(-1.0, 10.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateDiscountedPrice(10.0, -5.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateDiscountedPrice(10.0, 150.0));
    }

    @Test
    void isQuantitySufficient_negativeArguments_throwException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.isQuantitySufficient(-1, 1));
        assertThrows(IllegalArgumentException.class, () -> calculator.isQuantitySufficient(1, -1));
    }
}