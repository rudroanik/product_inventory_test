package com.example.product_inventory;

public class ProductCalculator {

    public double calculateDiscountedPrice(double originalPrice, double discountRate) {
        if (originalPrice < 0) {
            throw new IllegalArgumentException("originalPrice must be >= 0");
        }
        if (discountRate < 0 || discountRate > 100) {
            throw new IllegalArgumentException("discountRate must be between 0 and 100");
        }
        double discountFraction = discountRate / 100.0;
        double discountAmount = originalPrice * discountFraction;
        double finalPrice = originalPrice - discountAmount;

        if (finalPrice < 0) {
            finalPrice = 0;
        }
        return finalPrice;
    }

    public boolean isQuantitySufficient(int currentQuantity, int requiredQuantity) {
        if (currentQuantity < 0 || requiredQuantity < 0) {
            throw new IllegalArgumentException("quantities must be non-negative");
        }
        return currentQuantity >= requiredQuantity;
    }
}
