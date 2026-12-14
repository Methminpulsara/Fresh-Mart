package com.esoft.model;
import com.esoft.patterns.observer.OrderObserver;
import com.esoft.patterns.state.OrderState;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private  String orderId;
    private  Customer customer;
    private  ArrayList<OrderItem> items;
    private  String deliveryDate;
    private  DeliveryTime deliveryTimeSlot;
    private OrderState state;
    private  ArrayList<OrderObserver> observers;


    public Order(String orderId, Customer customer, ArrayList<OrderItem> items, String deliveryDate, DeliveryTime deliveryTimeSlot, OrderState state) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {
            this.items.add(items.get(i).copy());
        }

        this.deliveryDate = deliveryDate;
        this.deliveryTimeSlot = deliveryTimeSlot;
        this.state = state;
        this.observers = new ArrayList<>();    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public ArrayList<OrderItem> getItems() {
        ArrayList<OrderItem> copies = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            copies.add(items.get(i).copy());
        }
        return copies;
    }

    public void setItems(List<OrderItem> items) {
        this.items = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            this.items.add(items.get(i).copy());
        }
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public DeliveryTime getDeliveryTimeSlot() {
        return deliveryTimeSlot;
    }

    public void setDeliveryTimeSlot(DeliveryTime deliveryTimeSlot) {
        this.deliveryTimeSlot = deliveryTimeSlot;
    }

    public OrderState getState() {
        return state;
    }
    public OrderStatus getStatus() {
        return state.getStatus();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public ArrayList<OrderObserver> getObservers() {
        return observers;
    }

    public void setObservers(ArrayList<OrderObserver> observers) {
        this.observers = observers;
    }

    public void addObserver(OrderObserver observer){
        if(observer != null){
            observers.add(observer);
        }
    }

    public void notifyStatus(){
        notifyObservers();
    }

    private void notifyObservers() {
        for (int i = 0; i < observers.size(); i++) {
            observers.get(i).update(this);
        }
    }

    public void changeState(OrderState newState){
        if (newState != null) {
            state = newState;
            notifyObservers();
        }
    }

    public boolean dispatch() {
        return state.dispatch(this);
    }

    public boolean deliver() {
        return state.deliver(this);
    }

    public boolean cancel() {
        return state.cancel(this);
    }


}
