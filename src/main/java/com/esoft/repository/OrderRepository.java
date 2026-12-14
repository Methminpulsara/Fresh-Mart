package com.esoft.repository;

import com.esoft.model.Order;

import java.util.ArrayList;

public interface OrderRepository {

    void add(Order order);
    Order findById(String orderId);
    ArrayList<Order> findAll();
    ArrayList<Order> findByCustomerNic(String nic);
}
