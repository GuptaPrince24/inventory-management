package com.koerber.order_service.service;

import com.koerber.order_service.dto.*;
import com.koerber.order_service.entity.Order;
import com.koerber.order_service.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldPlaceOrderSuccessfully() {

        InventoryReserveResponse inventoryResponse =
                new InventoryReserveResponse(
                        1005L,
                        "Smartwatch",
                        List.of(1L, 2L)
                );

        when(restTemplate.postForObject(
                anyString(),
                any(InventoryUpdateRequest.class),
                eq(InventoryReserveResponse.class)
        )).thenReturn(inventoryResponse);

        when(repository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OrderRequest request = new OrderRequest();
        request.setProductId(1005L);
        request.setQuantity(5);

        OrderResponse response = orderService.placeOrder(request);

        assertEquals("PLACED", response.getStatus());
        assertEquals("Smartwatch", response.getProductName());
        assertEquals(List.of(1L, 2L), response.getReservedFromBatchIds());

        verify(repository).save(any(Order.class));
        verify(restTemplate).postForObject(anyString(), any(), eq(InventoryReserveResponse.class));
    }
}