package com.esoft.repository;

import com.esoft.model.Product;
import com.esoft.model.ProductCategory;

import java.util.ArrayList;

public class ProducteRepositoryImpl implements ProductRepository {
    private final ArrayList<Product> products = new ArrayList<Product>();

    @Override
    public boolean add(Product product) {
        if (findById(product.getProductId()) != null) return false;
        products.add(product);
        return true;
    }

    @Override
    public Product findById(String productId) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equalsIgnoreCase(productId.trim())) {
                return products.get(i);
            }
        }
        return null;
    }

    @Override
    public ArrayList<Product> findAll() {
        return new ArrayList<Product>(products);
    }

    @Override
    public ArrayList<Product> findByCategory(ProductCategory category) {
        ArrayList<Product> result = new ArrayList<Product>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCategory() == category) result.add(products.get(i));
        }
        return result;
    }

    @Override
    public boolean update(Product product) {
        return findById(product.getProductId()) != null;
    }

    @Override
    public boolean remove(String productId) {
        Product product = findById(productId);
        if (product == null) return false;
        products.remove(product);
        return true;
    }
}
