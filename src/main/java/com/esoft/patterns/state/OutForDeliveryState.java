package com.esoft.patterns.state;

import com.esoft.model.Order;
import com.esoft.model.OrderStatus;

public class OutForDeliveryState implements OrderState {
    @Override
    public OrderStatus getStatus() {
        return OrderStatus.OUT_FOR_DELIVERY;
    }

    @Override
    public boolean dispatch(Order order) {
        return false;
    }

    @Override
    public boolean deliver(Order order) {
        order.changeState(new DeliveredState());
        return true;
    }

    @Override
    public boolean cancel(Order order) {
        return false;
    }
}

