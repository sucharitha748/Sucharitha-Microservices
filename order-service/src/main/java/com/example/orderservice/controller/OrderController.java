package com.example.orderservice.controller;

import com.example.orderservice.dto.UserResponse;
import com.example.orderservice.model.Order;
import com.example.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(
            @PathVariable Long id) {

        Order order = orderService.getOrderById(id);

        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        UserResponse user =
                orderService.getUserFromUserService(
                        order.getUserId()
                );

        if (user == null) {
            return ResponseEntity
                    .status(503)
                    .body("User Service is unavailable or user was not found");
        }

        // Step 3: Return order + user
        return ResponseEntity.ok(
                new OrderResponse(order, user)
        );
    }

    public static class OrderResponse {

        private final Order order;
        private final UserResponse user;

        public OrderResponse(
                Order order,
                UserResponse user) {

            this.order = order;
            this.user = user;
        }

        public Order getOrder() {
            return order;
        }

        public UserResponse getUser() {
            return user;
        }
    }
}