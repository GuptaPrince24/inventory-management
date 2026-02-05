package com.koerber.order_service.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koerber.order_service.dto.InventoryUpdateRequest;
import com.koerber.order_service.dto.OrderRequest;
import com.koerber.order_service.dto.OrderResponse;
import com.koerber.order_service.entity.Order;
import com.koerber.order_service.service.OrderService;
@CrossOrigin
@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderResponse placeOrder(@RequestBody OrderRequest request) {
        return service.placeOrder(request);
    }
}
