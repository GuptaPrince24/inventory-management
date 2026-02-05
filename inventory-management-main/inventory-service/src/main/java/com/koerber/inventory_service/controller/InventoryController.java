package com.koerber.inventory_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koerber.inventory_service.dto.BatchResponse;
import com.koerber.inventory_service.dto.InventoryReserveResponse;
import com.koerber.inventory_service.dto.InventoryResponse;
import com.koerber.inventory_service.dto.InventoryUpdateRequest;
import com.koerber.inventory_service.entity.InventoryBatch;
import com.koerber.inventory_service.service.InventoryService;
@CrossOrigin
@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping("/{productId}")
    public InventoryResponse getInventory(@PathVariable Long productId) {

        List<InventoryBatch> batches = service.getInventory(productId);

        List<BatchResponse> batchResponses = batches.stream()
                .map(b -> new BatchResponse(
                        b.getBatchId(),
                        b.getQuantity(),
                        b.getExpiryDate()
                ))
                .toList();

        InventoryBatch first = batches.get(0);

        return new InventoryResponse(
                first.getProductId(),
                first.getProductName(),
                batchResponses
        );
    }


    @PostMapping("/update")
    public InventoryReserveResponse reserveInventory(
            @RequestBody InventoryUpdateRequest request) {

        List<Long> batchIds =
                service.reserveInventory(request.getProductId(), request.getQuantity());

        InventoryBatch batch =
                service.getAnyBatch(request.getProductId());

        return new InventoryReserveResponse(
                request.getProductId(),
                batch.getProductName(),
                batchIds
        );
    }
}
