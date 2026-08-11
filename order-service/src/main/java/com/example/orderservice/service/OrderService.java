package com.example.orderservice.service;

import com.example.orderservice.dto.UserResponse;
import com.example.orderservice.model.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();

    private final RestClient restClient;

    @Value("${user.service.url}")
    private String userServiceUrl;

    public OrderService(RestClient restClient) {

        this.restClient = restClient;

        orders.add(
            new Order(101L, 1L, "Laptop", 50000)
        );

        orders.add(
            new Order(102L, 2L, "Mobile Phone", 25000)
        );

        orders.add(
            new Order(103L, 3L, "Headphones", 3000)
        );
    }

    public Order getOrderById(Long id) {

        return orders.stream()
                .filter(order -> order.getOrderId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public UserResponse getUserFromUserService(Long userId) {

        try {

            return restClient.get()
                    .uri(userServiceUrl + "/api/users/" + userId)
                    .retrieve()
                    .body(UserResponse.class);

        } catch (RestClientResponseException ex) {

            return null;
        }
    }
}


/*
package com.example.orderservice.service;

import com.example.orderservice.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();

    public OrderService() {

        orders.add(
            new Order(101L, 1L, "Laptop", 50000)
        );

        orders.add(
            new Order(102L, 2L, "Mobile Phone", 25000)
        );

        orders.add(
            new Order(103L, 3L, "Headphones", 3000)
        );
    }

    public Order getOrderById(Long id) {

        return orders.stream()
                .filter(order -> order.getOrderId().equals(id))
                .findFirst()
                .orElse(null);
    }
}*/