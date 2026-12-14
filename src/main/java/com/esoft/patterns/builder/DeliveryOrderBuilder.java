package com.esoft.patterns.builder;

import com.esoft.model.*;
import com.esoft.patterns.state.OrderState;

import java.util.ArrayList;

public class DeliveryOrderBuilder {
    private String orderId;
    private Customer customer;
    private ArrayList<OrderItem> items;

    private String deliveryDate;
    private DeliveryTime timeSlot;
    private OrderStatus initialStatus;
    private String validationMessage;

    public DeliveryOrderBuilder(String orderId, Customer customer) {

        this.orderId = orderId;
        this.customer = customer;

        this.items = new ArrayList<OrderItem>();

        this.initialStatus = OrderStatus.PLACED;
        this.validationMessage = "";
    }

    // Getters

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<OrderItem> getItems() {

        ArrayList<OrderItem> copies =
                new ArrayList<OrderItem>();

        for (int i = 0; i < items.size(); i++) {

            copies.add(items.get(i).copy());
        }

        return copies;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public DeliveryTime getDeliveryTimeSlot() {
        return timeSlot;
    }

    public OrderStatus getInitialStatus() {
        return initialStatus;
    }

    // Add products to the order

    public boolean addProduct(Product product, int quantity) {

        if (product == null) {
            validationMessage = "Product was not found.";
            return false;
        }

        if (quantity <= 0) {
            validationMessage = "Quantity must be greater than zero.";
            return false;
        }

        int existingQuantity = 0;

        for (int i = 0; i < items.size(); i++) {

            OrderItem item = items.get(i);

            if (item.getProductId().equalsIgnoreCase(
                    product.getProductId())) {

                existingQuantity = item.getQuantity();
            }
        }

        int totalQuantity = existingQuantity + quantity;

        if (!product.canOrder(totalQuantity)) {

            validationMessage =
                    "Product must be In Stock and have enough quantity: "
                            + product.getProductId();

            return false;
        }

        if (existingQuantity > 0) {

            for (int i = 0; i < items.size(); i++) {

                OrderItem item = items.get(i);

                if (item.getProductId().equalsIgnoreCase(
                        product.getProductId())) {

                    item.setQty(totalQuantity);
                }
            }

        } else {

            OrderItem orderItem = new OrderItem(
                    product.getProductId(),
                    product.getName(),
                    product.getCategory(),
                    product.getUnitPrice(),
                    quantity
            );

            items.add(orderItem);
        }

        validationMessage = "";

        return true;
    }

    // Set delivery date

    public DeliveryOrderBuilder setDeliveryDate(String date) {

        this.deliveryDate = date;

        return this;
    }

    // Set delivery time slot

    public DeliveryOrderBuilder setDeliveryTimeSlot(
            DeliveryTime slot) {

        this.timeSlot = slot;

        return this;
    }

    // Set initial order status

    public DeliveryOrderBuilder setInitialStatus(
            OrderStatus status) {

        this.initialStatus = status;

        return this;
    }

    // Validate order details

    public boolean isValid() {

        if (customer == null) {

            validationMessage =
                    "A registered customer is required.";

            return false;
        }

        if (items.isEmpty()) {

            validationMessage =
                    "An order must contain at least one product.";

            return false;
        }

        if (!InputValidator.isFutureDate(deliveryDate)) {

            validationMessage =
                    "Enter a valid future delivery date. Same-day delivery is not allowed.";

            return false;
        }

        if (timeSlot == null) {

            validationMessage =
                    "Select a delivery time slot.";

            return false;
        }

        if (initialStatus != OrderStatus.PLACED) {

            validationMessage =
                    "A new order must start with Placed status.";

            return false;
        }

        double productTotal = 0.0;
        double highestMinimum = 0.0;

        for (int i = 0; i < items.size(); i++) {

            OrderItem item = items.get(i);

            productTotal =
                    productTotal + item.getLineTotal();

            PricingStrategy strategy =
                    PricingStrategyFactory.getStrategy(
                            item.getCategory());

            if (strategy != null) {

                if (strategy.getMinimumOrderValue()
                        > highestMinimum) {

                    highestMinimum =
                            strategy.getMinimumOrderValue();
                }
            }
        }

        if (productTotal < highestMinimum) {

            validationMessage =
                    "Order total must be at least LKR "
                            + String.format("%.2f", highestMinimum);

            return false;
        }

        validationMessage = "";

        return true;
    }

    // Build the final delivery order

    public Order build() {

        if (!isValid()) {
            return null;
        }

        OrderState startingState = new PlacedState();

        return new Order(
                orderId,
                customer,
                items,
                deliveryDate,
                timeSlot,
                startingState
        );
    }

    // Get validation message

    public String getValidationMessage() {

        return validationMessage;
    }
}
