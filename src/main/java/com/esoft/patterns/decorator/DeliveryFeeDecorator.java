package com.esoft.patterns.decorator;

public class DeliveryFeeDecorator extends BillDecorator{
    private final double deliveryFee;

    public DeliveryFeeDecorator(BillComponent bill, double deliveryFee) {
        super(bill);
        this.deliveryFee = deliveryFee;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    @Override
    public double getAmount() {
        return bill.getAmount() + deliveryFee;
    }
}
