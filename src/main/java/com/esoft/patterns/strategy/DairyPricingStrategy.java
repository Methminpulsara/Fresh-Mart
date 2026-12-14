package com.esoft.patterns.strategy;

import com.esoft.model.ProductCategory;

public class DairyPricingStrategy implements PricingStrategy{
    @Override
    public ProductCategory getCategory() {
        return ProductCategory.DAIRY;
    }

    @Override
    public double getDeliveryFee() {
        return 400.0;
    }

    @Override
    public double getMinimumOrderValue() {
        return 3000.0;
    }


    @Override
    public double getDiscountRate() {
        return 0.08;
    }

    @Override
    public double getTaxRate() {
        return 0.08;
    }
}
