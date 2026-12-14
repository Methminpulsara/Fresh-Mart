package com.esoft.model;

public class OrderItem {
    private String productId;
    private String productName;
    private ProductCategory category;
    private double price;
    private int qty;

    public OrderItem(String productId, String productName, ProductCategory category, double price, int qty) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.qty = qty;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        if(qty >  0){
            this.qty = qty;
        }
    }

    public OrderItem copy(){
        return new OrderItem(productId, productName, category, price, qty);
    }


}
