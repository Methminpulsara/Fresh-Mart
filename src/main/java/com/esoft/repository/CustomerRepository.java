package com.esoft.repository;

import com.esoft.model.Customer;
import java.util.List;
public interface CustomerRepository {
    boolean add (Customer customer);
    Customer findByNic(String nic);
    List<Customer> findAll();
}
