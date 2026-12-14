package com.esoft.patterns.state;

import com.esoft.model.Order;
import com.esoft.model.OrderStatus;

public class PlacedState implements OrderState {

    @Override
    public boolean dispatch(Order order) {
        order.changeState(new OutForDeliveryState());
        return true;
    }

    @Override
    public boolean deliver(Order order) { return false; }

    @Override
    public boolean cancel(Order order) {
        order.changeState(new CancelledState());
        return true;
    }
    @Override
    public OrderStatus getStatus() {
        return OrderStatus.PLACED;
    }
}
