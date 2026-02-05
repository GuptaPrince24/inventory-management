package com.koerber.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InventoryUpdateRequest {
    private Long productId;
    private int quantity;
}