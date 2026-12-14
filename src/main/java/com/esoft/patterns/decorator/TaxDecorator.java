package com.esoft.patterns.decorator;

public class TaxDecorator extends BillDecorator {
    private final double tax;

    public TaxDecorator(BillComponent bill, double tax) {
        super(bill);
        this.tax = tax;
    }

    public double getTax() {
        return tax;
    }

    @Override
    public double getAmount() {
        return bill.getAmount() + tax;
    }
}
