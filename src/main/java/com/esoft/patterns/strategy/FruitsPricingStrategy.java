package com.esoft.patterns.strategy;

import com.esoft.model.ProductCategory;

public class FruitsPricingStrategy implements PricingStrategy{
    @Override
    public ProductCategory getCategory() {
        return ProductCategory.FRUITS;
    }

    @Override
    public double getDeliveryFee() {
        return 350.0;
    }

    @Override
    public double getMinimumOrderValue() {
        return 2500.0;
    }

    @Override
    public double getDiscountRate() {
        return 0.05;
    }

    @Override
    public double getTaxRate() {
        return 0.05;
    }
}
