package com.taingy.graphql_demo.data.repository;

import com.taingy.graphql_demo.data.entity.Salesperson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalespersonRepository extends JpaRepository<Salesperson, Long> {
}
