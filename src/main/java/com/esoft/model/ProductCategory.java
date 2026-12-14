package com.esoft.model;

public enum ProductCategory {
    VEGETABLES("Vegetables"),
    FRUITS("Fruits"),
    DAIRY("Dairy"),
    HOUSEHOLD_ESSENTIALS("Household Essentials");

    private String displayName;

    ProductCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;

    }
}
