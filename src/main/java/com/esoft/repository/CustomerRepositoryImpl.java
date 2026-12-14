package com.esoft.repository;

import com.esoft.model.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerRepositoryImpl implements  CustomerRepository {

    private  ArrayList<Customer> customers = new ArrayList<Customer>();
    @Override
    public boolean add(Customer customer) {
        if (findByNic(customer.getNic()) != null) return false;
        customers.add(customer);
        return true;
    }

    @Override
    public Customer findByNic(String nic) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getNic().equalsIgnoreCase(nic.trim())) {
                return customers.get(i);
            }
        }
        return null;
    }

    @Override
    public ArrayList<Customer> findAll() {
        return new ArrayList<Customer>(customers);
    }
}
