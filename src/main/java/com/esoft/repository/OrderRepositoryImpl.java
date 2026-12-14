package com.esoft.repository;

import com.esoft.model.Order;

import java.util.ArrayList;

public class OrderRepositoryImpl implements OrderRepository{
    private final ArrayList<Order> orders = new ArrayList<Order>();

    @Override
    public void add(Order order) {
        orders.add(order);
    }

    @Override
    public Order findById(String orderId) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderId().equalsIgnoreCase(orderId.trim())) {
                return orders.get(i);
            }
        }
        return null;
    }

    @Override
    public ArrayList<Order> findAll() {
        return new ArrayList<Order>(orders);
    }

    @Override
    public ArrayList<Order> findByCustomerNic(String nic) {
        ArrayList<Order> result = new ArrayList<Order>();
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getCustomer().getNic().equalsIgnoreCase(nic.trim())) {
                result.add(orders.get(i));
            }
        }
        return result;
    }
}
