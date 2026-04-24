package com.example.orderservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.example.orderservice.client.UserClient;

@RestController
public class OrderController {

    private final UserClient userClient;

    // Inject UserClient, not FeignContext
    public OrderController(UserClient userClient) {
        this.userClient = userClient;
    }

    @GetMapping("/orders/{id}/user")
    public String getOrderUser(@PathVariable Long id) {
        return userClient.getUserById(id);
    }
}
