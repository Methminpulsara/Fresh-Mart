package com.esoft.patterns.state;

import com.esoft.model.Order;
import com.esoft.model.OrderStatus;

public class CancelledState implements OrderState{
    @Override
    public OrderStatus getStatus() {
        return OrderStatus.CANCELLED;
    }

    @Override
    public boolean dispatch(Order order) {
        return false;
    }

    @Override
    public boolean deliver(Order order) {
        return false;

    }

   @Override
    public boolean cancel(Order order) {

        return false;
    }
}
