package com.esoft.service;

import com.esoft.model.Customer;
import com.esoft.model.DeliveryTime;
import com.esoft.model.Order;
import com.esoft.model.Product;
import com.esoft.repository.CustomerRepository;
import com.esoft.repository.OrderRepository;
import com.esoft.repository.ProductRepository;

import java.util.ArrayList;

public class OrderService {

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    private int nextOrderNumber = 1;
    private String lastMessage = "";

    public OrderService(CustomerRepository customerRepository,
                        ProductRepository productRepository,
                        OrderRepository orderRepository) {

        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    // Place a delivery order
    public Order placeOrder(String nic, ArrayList<String> productIds,
                            ArrayList<Integer> quantities, String deliveryDate,
                            DeliveryTime timeSlot) {

        if (!InputValidator.isValidNic(nic)) {
            lastMessage = "NIC format is invalid.";
            return null;
        }

        Customer customer = customerRepository.findByNic(nic);

        if (customer == null) {
            lastMessage = "Customer is not registered. Please register first.";
            return null;
        }

        if (productIds == null || quantities == null
                || productIds.size() == 0
                || productIds.size() != quantities.size()) {

            lastMessage = "Select at least one product and enter its quantity.";
            return null;
        }

        String orderId = String.format("FM%04d", nextOrderNumber);

        DeliveryOrderBuilder builder =
                new DeliveryOrderBuilder(orderId, customer);

        builder.setDeliveryDate(deliveryDate);
        builder.setDeliveryTimeSlot(timeSlot);
        builder.setInitialStatus(OrderStatus.PLACED);


        for (int i = 0; i < productIds.size(); i++) {

            String productId = productIds.get(i);
            Integer quantity = quantities.get(i);

            if (!InputValidator.isNotBlank(productId)) {
                lastMessage = "Product ID is required.";
                return null;
            }

            if (quantity == null || quantity <= 0) {
                lastMessage = "Quantity must be greater than zero.";
                return null;
            }

            Product product = productRepository.findById(productId);

            if (product == null) {
                lastMessage = "Product was not found: " + productId;
                return null;
            }

            if (!builder.addProduct(product, quantity)) {
                lastMessage = builder.getValidationMessage();
                return null;
            }
        }

        // Validate and create the order

        Order order = builder.build();

        if (order == null) {
            lastMessage = builder.getValidationMessage();
            return null;
        }

        ArrayList<OrderItem> items = order.getItems();

        // Check stock for all products before reducing quantities

        for (int i = 0; i < items.size(); i++) {

            OrderItem item = items.get(i);

            Product product =
                    productRepository.findById(item.getProductId());

            if (product == null || !product.canOrder(item.getQuantity())) {

                lastMessage = "Stock changed. Check the product quantities and submit the order again.";
                return null;
            }
        }

        // Reduce stock after all products have passed validation

        for (int i = 0; i < items.size(); i++) {

            OrderItem item = items.get(i);

            Product product =
                    productRepository.findById(item.getProductId());

            product.reduceStock(item.getQuantity());

            productRepository.update(product);
        }

        // Register the customer notification observer

        order.addObserver(new CustomerNotificationObserver());

        orderRepository.add(order);

        order.notifyCurrentStatus();

        nextOrderNumber++;

        lastMessage = "Order placed successfully.";

        return order;
    }

    // Get the last operation message

    public String getLastMessage() {
        return lastMessage;
    }

    // Cancel an order

    public String cancelOrder(String orderId, String nic) {

        if (!InputValidator.isNotBlank(orderId)
                || !InputValidator.isValidNic(nic)) {

            return "Enter a valid order ID and customer NIC.";
        }

        Order order = orderRepository.findById(orderId);

        if (order == null) {
            return "Order was not found.";
        }

        if (!order.getCustomer().getNic().equalsIgnoreCase(nic.trim())) {
            return "You can only cancel your own order.";
        }

        if (!order.cancel()) {
            return "This order cannot be cancelled. Cancellation is allowed only before Out for Delivery.";
        }

        // Return the ordered quantities to stock

        ArrayList<OrderItem> items = order.getItems();

        for (int i = 0; i < items.size(); i++) {

            OrderItem item = items.get(i);

            Product product =
                    productRepository.findById(item.getProductId());

            if (product != null) {

                product.restoreStock(item.getQuantity());

                productRepository.update(product);
            }
        }

        return "Order cancelled. The ordered stock has been returned.";
    }

    // Change order status to Out for Delivery

    public String dispatchOrder(String orderId) {

        if (!InputValidator.isNotBlank(orderId)) {
            return "Order ID is required.";
        }

        Order order = orderRepository.findById(orderId);

        if (order == null) {
            return "Order was not found.";
        }

        if (!order.dispatch()) {
            return "This order cannot move to Out for Delivery from its current status.";
        }

        return "Order status changed to Out for Delivery.";
    }

    // Mark order as Delivered

    public String deliverOrder(String orderId) {

        if (!InputValidator.isNotBlank(orderId)) {
            return "Order ID is required.";
        }

        Order order = orderRepository.findById(orderId);

        if (order == null) {
            return "Order was not found.";
        }

        if (!order.deliver()) {
            return "Only an Out for Delivery order can be marked Delivered.";
        }

        return "Order status changed to Delivered.";
    }

    // View customer order history

    public ArrayList<Order> history(String nic) {

        if (!InputValidator.isValidNic(nic)) {
            return new ArrayList<Order>();
        }

        return orderRepository.findByCustomerNic(nic);
    }

    // View all orders

    public ArrayList<Order> allOrders() {
        return orderRepository.findAll();
    }

    // Find an order by ID

    public Order findById(String orderId) {

        if (!InputValidator.isNotBlank(orderId)) {
            return null;
        }

        return orderRepository.findById(orderId);
    }

}
