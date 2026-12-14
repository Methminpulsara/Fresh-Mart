package com.esoft.patterns.strategy;

import com.esoft.model.ProductCategory;

public class HouseholdPricingStrategy implements PricingStrategy{
    @Override
    public ProductCategory getCategory() { return ProductCategory.HOUSEHOLD_ESSENTIALS; }
    @Override
    public double getDeliveryFee() { return 500.0; }
    @Override
    public double getMinimumOrderValue() { return 4000.0; }
    @Override
    public double getDiscountRate() { return 0.1; }
    @Override
    public double getTaxRate() { return 0.1; }
}
