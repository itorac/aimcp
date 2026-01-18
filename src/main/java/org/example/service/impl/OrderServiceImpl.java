package org.example.service.impl;

import org.example.dao.OrderRepository;
import org.example.entity.Order;
import org.example.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;

public class OrderServiceImpl implements OrderService {


    @Autowired
    private OrderRepository orderRepository;


    @Override
    public Order save(Order order) {
        return this.orderRepository.save(order);
    }
}
