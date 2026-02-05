package com.koerber.order_service.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.koerber.order_service.dto.InventoryReserveResponse;
import com.koerber.order_service.dto.InventoryUpdateRequest;
import com.koerber.order_service.dto.OrderRequest;
import com.koerber.order_service.dto.OrderResponse;
import com.koerber.order_service.entity.Order;
import com.koerber.order_service.exception.OrderValidationException;
import com.koerber.order_service.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final RestTemplate restTemplate;

    @Value("${spring.inventory.service.url}")
    private String inventoryServiceUrl;

    public OrderService(OrderRepository repository,
                        RestTemplate restTemplate,
                        @Value("${spring.inventory.service.url}") String inventoryUrl) {
        this.repository = repository;
        this.restTemplate = restTemplate;
        this.inventoryServiceUrl = inventoryUrl;
    }

    public OrderResponse placeOrder(OrderRequest request) {

        InventoryReserveResponse invResponse;

        try {
            invResponse = restTemplate.postForObject(
                    inventoryServiceUrl + "/inventory/update",
                    new InventoryUpdateRequest(
                            request.getProductId(),
                            request.getQuantity()
                    ),
                    InventoryReserveResponse.class
            );
        } catch (HttpClientErrorException.BadRequest ex) {
            throw new OrderValidationException(ex.getResponseBodyAsString());
        }

        Order order = new Order();
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        Order saved = repository.save(order);

        return new OrderResponse(
                saved.getOrderId(),
                saved.getProductId(),
                invResponse.getProductName(),
                saved.getQuantity(),
                saved.getStatus(),
                invResponse.getReservedBatchIds(),
                "Order placed. Inventory reserved."
        );
    }
}
