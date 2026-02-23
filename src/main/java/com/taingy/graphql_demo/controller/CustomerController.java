package com.taingy.graphql_demo.controller;

import com.taingy.graphql_demo.request.CustomerInput;
import com.taingy.graphql_demo.data.entity.Customer;
import com.taingy.graphql_demo.data.repository.CustomerRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @QueryMapping
    public Iterable<Customer> customers() {
        return this.customerRepository.findAll();
    }

    @QueryMapping
    public Customer customerById(@Argument Long id) {
        return this.customerRepository.findById(id).orElseThrow();
    }

    @QueryMapping
    public Customer customerByEmail(@Argument String email) {
        return this.customerRepository.findByEmail(email);
    }

    @MutationMapping
    public Customer createCustomer(@Argument(name = "input") CustomerInput input) {
        return this.customerRepository.save(input.getCustomerEntity());
    }

    @MutationMapping
    public Customer updateCustomer(@Argument Long id, @Argument(name = "input") CustomerInput input) {
        Customer customer = this.customerRepository.findById(id).orElseThrow();
        input.updateCustomerEntity(customer);
        return this.customerRepository.save(customer);
    }

    @MutationMapping
    public boolean deleteCustomer(@Argument Long id) {
        this.customerRepository.findById(id).orElseThrow();
        this.customerRepository.deleteById(id);
        return true;
    }
}
