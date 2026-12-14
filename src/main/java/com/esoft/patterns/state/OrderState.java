package com.esoft.patterns.state;

import com.esoft.model.Order;
import com.esoft.model.OrderStatus;

public interface OrderState {
    OrderStatus getStatus();
    boolean dispatch(Order order);
    boolean deliver(Order order);
    boolean cancel(Order order);

}
