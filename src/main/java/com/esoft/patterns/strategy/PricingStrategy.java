package com.esoft.patterns.strategy;

import com.esoft.model.ProductCategory;

public interface PricingStrategy {
    ProductCategory getCategory();
    double getDeliveryFee();
    double getMinimumOrderValue();
    double getDiscountRate();
    double getTaxRate();
}
