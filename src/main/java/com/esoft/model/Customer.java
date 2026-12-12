package com.esoft.model;

public class Customer {
    private String nic;
    private String name;
    private String phone;
    private String address;
    private String email;

    public String getNic() {
        return nic;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Customer(String nic, String name, String phone, String address, String email) {
        this.nic = nic;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.email = email;
    }
}
