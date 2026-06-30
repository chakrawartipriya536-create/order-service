package com.enigma.orderservice.service;

import com.enigma.orderservice.dto.OrderRequest;
import com.enigma.orderservice.dto.ProductResponse;
import com.enigma.orderservice.entity.CustomerOrder;
import com.enigma.orderservice.entity.OrderStatus;
import com.enigma.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import com.enigma.orderservice.exception.ProductNotFoundException;

import java.time.LocalDateTime;

@Service
public class OrderService {

    @Value("${product.service.url}")
    private String productServiceUrl;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private OrderRepository orderRepository;

    public CustomerOrder createOrder(OrderRequest orderRequest) {

        ProductResponse product;

        try {
            product = restTemplate.getForObject(
                    productServiceUrl + "/" + orderRequest.getProductId() ,
                    ProductResponse.class
            );
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ProductNotFoundException(
                    "Product not found with id: " + orderRequest.getProductId()
            );
        }

        CustomerOrder order = new CustomerOrder();

        order.setProductId(orderRequest.getProductId());
        order.setQuantity(orderRequest.getQuantity());

        order.setTotalPrice(
                product.getPrice() * orderRequest.getQuantity()
        );
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PLACED);

        return orderRepository.save(order);
    }
}