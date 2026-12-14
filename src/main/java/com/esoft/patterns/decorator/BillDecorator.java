package com.esoft.patterns.decorator;

public  abstract class BillDecorator implements BillComponent {
    protected final BillComponent bill;

    public BillDecorator(BillComponent bill) {
        this.bill = bill;
    }

    public BillComponent getBill() {
        return bill;
    }
}
