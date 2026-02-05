package com.koerber.inventory_service.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BatchResponse {
    private Long batchId;
    private Integer quantity;
    private LocalDate expiryDate;
}
