package com.esoft.service;

import com.esoft.model.Customer;
import com.esoft.repository.CustomerRepository;

public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public String register(String nic, String name, String phone,
                           String address, String email) {
        if (!InputValidator.isValidNic(nic)) {
            return "NIC format is invalid. Use 9 digits followed by V/X, or 12 digits.";
        }
        if (!InputValidator.isNotBlank(name)) {
            return "Full name is required.";
        }
        if (!InputValidator.isValidPhone(phone)) {
            return "Enter a valid contact number.";
        }
        if (!InputValidator.isNotBlank(address)) {
            return "Delivery address is required.";
        }
        if (!InputValidator.isValidEmail(email)) {
            return "Enter a valid email address.";
        }
        if (repository.findByNic(nic) != null) {
            return "This NIC is already registered.";
        }

        Customer customer = new Customer(nic, name, phone, address, email);
        if (!repository.add(customer)) {
            return "Customer could not be registered.";
        }
        return "Customer registered successfully.";
    }

    public String update(String nic, String name, String phone,
                         String address, String email) {
        Customer customer = repository.findByNic(nic);
        if (customer == null) {
            return "Customer is not registered. Please register first.";
        }
        if (!InputValidator.isNotBlank(name)) {
            return "Full name is required.";
        }
        if (!InputValidator.isValidPhone(phone)) {
            return "Enter a valid contact number.";
        }
        if (!InputValidator.isNotBlank(address)) {
            return "Delivery address is required.";
        }
        if (!InputValidator.isValidEmail(email)) {
            return "Enter a valid email address.";
        }

        customer.setName(name);
        customer.setPhone(phone);
        customer.setAddress(address);
        customer.setEmail(email);
        return "Customer details updated successfully.";
    }

    public Customer findByNic(String nic) {
        if (!InputValidator.isValidNic(nic)) {
            return null;
        }
        return repository.findByNic(nic);
    }
}
