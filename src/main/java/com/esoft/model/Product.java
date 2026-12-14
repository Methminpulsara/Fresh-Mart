package com.esoft.model;

public class Product {
    private String productId;
    private String name;
    private ProductCategory category;
    private double price;
    private int stockQty;
    private StockStatus stockStatus;

    public Product(String productId, String name, ProductCategory category,double price, int stockQty, StockStatus stockStatus) {
        this.productId = productId.trim().toUpperCase();
        this.name = name.trim();
        this.category = category;
        this.price = price;
        this.stockQty = stockQty;
        if (stockQty == 0) {
            this.stockStatus = StockStatus.OUT_OF_STOCK;
        } else {
            this.stockStatus = stockStatus;
        }
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public double getUnitPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQty;
    }

    public StockStatus getStockStatus() {
        return stockStatus;
    }

    public void setName(String name) {
        this.name = name.trim();
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public void setUnitPrice(double price) {
        this.price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            return;
        }

        this.stockQty = stockQuantity;

        if (stockQuantity == 0) {
            this.stockStatus = StockStatus.OUT_OF_STOCK;
        } else if (this.stockStatus == StockStatus.OUT_OF_STOCK) {
            this.stockStatus = StockStatus.IN_STOCK;
        }
    }

    public void setStockStatus(StockStatus stockStatus) {
        if (stockQty == 0) {
            this.stockStatus = StockStatus.OUT_OF_STOCK;
        } else if (stockStatus != null) {
            this.stockStatus = stockStatus;
        }
    }

    public boolean canOrder(int quantity) {
        return quantity > 0
                && stockStatus == StockStatus.IN_STOCK
                && stockQty >= quantity;
    }

    public boolean reduceStock(int quantity) {
        if (!canOrder(quantity)) {
            return false;
        }

        setStockQuantity(stockQty - quantity);
        return true;
    }

    public void restoreStock(int quantity) {
        if (quantity > 0) {
            setStockQuantity(stockQty + quantity);
        }
    }
}
