package com.esoft.patterns.decorator;

public class ProductTotalComponent implements BillComponent{
    private final double productTotal;

    public ProductTotalComponent(double productTotal) {
        this.productTotal = productTotal;
    }

    public double getProductTotal() {
        return productTotal;
    }

    @Override
    public double getAmount() {
        return productTotal;
    }
}
