package com.hystu.springboot_.service;

import com.hystu.springboot_.entity.Order;
import com.hystu.springboot_.mapper.OrderMapper;
import com.hystu.springboot_.entity.Factory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private FactoryService factoryService;

    public List<Order> getAllOrders() {
        return orderMapper.findAll();
    }

    public void addOrder(Order order) {
        orderMapper.insert(order);
    }

    public void deleteOrder(Long id) {
        orderMapper.delete(id);
    }

    public List<Factory> getAllFactories() {
        return factoryService.getAllFactories();
    }
}
