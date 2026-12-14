package com.esoft.service;

import com.esoft.model.Product;
import com.esoft.model.ProductCategory;
import com.esoft.model.StockStatus;
import com.esoft.repository.ProductRepository;

import java.util.ArrayList;

public class ProductService {
    private  ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public String addProduct(Product product) {
        if (product == null) {
            return "Product details are required.";
        }
        if (!InputValidator.isNotBlank(product.getProductId())) {
            return "Product ID is required.";
        }
        if (!InputValidator.isNotBlank(product.getName())) {
            return "Product name is required.";
        }
        if (product.getCategory() == null) {
            return "Select a product category.";
        }
        if (product.getUnitPrice() <= 0) {
            return "Unit price must be greater than zero.";
        }
        if (product.getStockQuantity() < 0) {
            return "Stock quantity cannot be negative.";
        }
        if (product.getStockStatus() == null) {
            return "Select a stock status.";
        }
        if (!repository.add(product)) {
            return "A product with this ID already exists.";
        }
        return "Product added successfully.";
    }

    public String updateProduct(String productId, String name, ProductCategory category, double price) {
        if (!InputValidator.isNotBlank(productId)) {
            return "Product ID is required.";
        }

        Product product = repository.findById(productId.trim());

        if (product == null) {
            return "Product was not found.";
        }
        if (!InputValidator.isNotBlank(name)) {
            return "Product name is required.";
        }
        if (category == null) {
            return "Select a category.";
        }
        if (price <= 0) {
            return "Unit price must be greater than zero.";
        }
        product.setName(name.trim());
        product.setCategory(category);
        product.setUnitPrice(price);

        repository.update(product);

        return "Product updated successfully.";
    }

    public String removeProduct(String productId) {
        if (!InputValidator.isNotBlank(productId)) {
            return "Product ID is required.";
        }
        if (repository.remove(productId.trim())) {
            return "Product removed successfully.";
        }
        return "Product was not found.";
    }

    public String updateStockQuantity(String productId, int quantity) {

        if (!InputValidator.isNotBlank(productId)) {
            return "Product ID is required.";
        }

        Product product = repository.findById(productId.trim());

        if (product == null) {
            return "Product was not found.";
        }

        if (quantity < 0) {
            return "Stock quantity cannot be negative.";
        }

        product.setStockQuantity(quantity);
        repository.update(product);

        return "Stock quantity updated successfully.";
    }

    public String updateStockStatus(String productId, StockStatus status) {

        if (!InputValidator.isNotBlank(productId)) {
            return "Product ID is required.";
        }

        Product product = repository.findById(productId.trim());

        if (product == null) {
            return "Product was not found.";
        }

        if (status == null) {
            return "Select a stock status.";
        }

        product.setStockStatus(status);

        repository.update(product);

        return "Stock status updated to "
                + product.getStockStatus().getDisplayName() + ".";
    }

    public Product findById(String productId) {

        if (!InputValidator.isNotBlank(productId)) {
            return null;
        }

        return repository.findById(productId.trim());
    }

    public ArrayList<Product> findAll() {

        return repository.findAll();
    }

    public ArrayList<Product> findByCategory(ProductCategory category) {

        if (category == null) {
            return new ArrayList<Product>();
        }

        return repository.findByCategory(category);
    }

    public ArrayList<Product> search(String searchText) {

        ArrayList<Product> result = new ArrayList<Product>();

        if (!InputValidator.isNotBlank(searchText)) {
            return result;
        }

        String text = searchText.trim().toLowerCase();
        ArrayList<Product> all = repository.findAll();
        for (int i = 0; i < all.size(); i++) {
            Product product = all.get(i);
            if (product.getProductId().toLowerCase().contains(text)
                    || product.getName().toLowerCase().contains(text)) {
                result.add(product);
            }
        }

        return result;
    }
}
