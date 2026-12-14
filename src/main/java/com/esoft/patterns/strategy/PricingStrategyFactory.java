package com.esoft.patterns.strategy;

import com.esoft.model.ProductCategory;

public class PricingStrategyFactory {
    public static PricingStrategy getStrategy(ProductCategory category) {
        switch (category) {
            case VEGETABLES:
                return new VegetablesPricingStrategy();
            case FRUITS:
                return new FruitsPricingStrategy();
            case DAIRY:
                return new DairyPricingStrategy();
            case HOUSEHOLD_ESSENTIALS:
                return new HouseholdPricingStrategy();
            default:
                return null;
        }
    }
}
