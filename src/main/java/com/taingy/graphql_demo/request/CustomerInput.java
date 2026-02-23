package com.taingy.graphql_demo.request;

import com.taingy.graphql_demo.data.entity.Customer;

public class CustomerInput {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipCode;


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }


    public Customer getCustomerEntity() {
        Customer customer = new Customer();
        customer.setFirstName(this.firstName);
        customer.setLastName(this.lastName);
        customer.setEmail(this.email);
        customer.setPhone(this.phone);
        customer.setAddress(this.address);
        customer.setCity(this.city);
        customer.setState(this.state);
        customer.setZipCode(this.zipCode);
        return customer;
    }

    public void updateCustomerEntity(Customer customer) {
        if (this.firstName != null) customer.setFirstName(this.firstName);
        if (this.lastName != null) customer.setLastName(this.lastName);
        if (this.email != null) customer.setEmail(this.email);
        if (this.phone != null) customer.setPhone(this.phone);
        if (this.address != null) customer.setAddress(this.address);
        if (this.city != null) customer.setCity(this.city);
        if (this.state != null) customer.setState(this.state);
        if (this.zipCode != null) customer.setZipCode(this.zipCode);
    }
}
