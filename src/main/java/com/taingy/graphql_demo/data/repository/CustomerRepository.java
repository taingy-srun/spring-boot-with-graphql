package com.taingy.graphql_demo.data.repository;

import com.taingy.graphql_demo.data.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

        Customer findByEmail(String email);
}
