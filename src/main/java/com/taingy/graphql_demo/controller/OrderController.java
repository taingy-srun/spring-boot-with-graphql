package com.taingy.graphql_demo.controller;

import com.taingy.graphql_demo.data.entity.Order;
import com.taingy.graphql_demo.data.repository.OrderRepository;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @QueryMapping
    public Iterable<Order> orders() {
        return orderRepository.findAll();
    }
}
