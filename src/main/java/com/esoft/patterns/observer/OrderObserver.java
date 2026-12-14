package com.esoft.patterns.observer;

import com.esoft.model.Order;

public interface OrderObserver {
    void update(Order order);
}
