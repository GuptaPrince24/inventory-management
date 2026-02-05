package com.koerber.order_service.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InventoryReserveResponse {
    private Long productId;
    private String productName;
    private List<Long> reservedBatchIds;
}