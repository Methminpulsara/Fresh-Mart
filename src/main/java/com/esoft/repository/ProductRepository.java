package com.esoft.repository;

import com.esoft.model.Product;
import com.esoft.model.ProductCategory;

import java.util.ArrayList;

public interface ProductRepository {
    boolean add(Product product);
    Product findById(String productId);
    ArrayList<Product> findAll();
    ArrayList<Product> findByCategory(ProductCategory category);
    boolean update(Product product);
    boolean remove(String productId);
}
