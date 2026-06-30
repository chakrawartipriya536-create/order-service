package com.enigma.orderservice.controller;

import com.enigma.orderservice.dto.OrderRequest;
import com.enigma.orderservice.entity.CustomerOrder;
import com.enigma.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public CustomerOrder createOrder(@RequestBody OrderRequest orderRequest) {
        return orderService.createOrder(orderRequest);
    }
}