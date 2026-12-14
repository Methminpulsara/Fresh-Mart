package com.esoft.patterns.decorator;

public class DiscountDecorator extends BillDecorator{
    private final double discount;

    public DiscountDecorator(BillComponent bill, double discount) {
        super(bill);
        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }

    @Override
    public double getAmount() {
        return bill.getAmount() - discount;
    }
}
