package com.esoft.patterns.strategy;

import com.esoft.model.ProductCategory;

public class VegetablesPricingStrategy implements PricingStrategy{
    @Override
    public ProductCategory getCategory() { return ProductCategory.VEGETABLES; }
    @Override
    public double getDeliveryFee() { return 300.0; }
    @Override
    public double getMinimumOrderValue() { return 2000.0; }
    @Override
    public double getDiscountRate() { return 0.05; }
    @Override
    public double getTaxRate() { return 0.05; }

}
