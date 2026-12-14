package com.esoft.patterns.observer;

import com.esoft.model.Order;

public class CustomerNotificationObserver implements OrderObserver{
    @Override
    public void update(Order order) {
        System.out.println("Notification for " + order.getCustomer().getName()
                + ": Order " + order.getOrderId() + " is now "
                + order.getStatus().getDisplayName() + ".");
    }
}
