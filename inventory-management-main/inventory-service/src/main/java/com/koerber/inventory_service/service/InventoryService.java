package com.koerber.inventory_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.koerber.inventory_service.entity.InventoryBatch;
import com.koerber.inventory_service.exception.InsufficientInventoryException;
import com.koerber.inventory_service.factory.InventoryStrategyFactory;
import com.koerber.inventory_service.repository.InventoryRepository;

import jakarta.transaction.Transactional;

@Service
public class InventoryService {

    private final InventoryRepository repository;
    private final InventoryStrategyFactory factory;

    public InventoryService(InventoryRepository repository,
                            InventoryStrategyFactory factory) {
        this.repository = repository;
        this.factory = factory;
    }

    public List<InventoryBatch> getInventory(Long productId) {
        List<InventoryBatch> batches = repository.findByProductIdOrderByExpiryDateAsc(productId);
        return factory.getStrategy().sort(batches);
    }

    @Transactional
    public List<Long> reserveInventory(Long productId, int quantity) {

        List<InventoryBatch> batches =
                repository.findByProductIdOrderByExpiryDateAsc(productId);

        int availableTotal = batches.stream()
                .mapToInt(InventoryBatch::getQuantity)
                .sum();

        if (quantity > availableTotal) {
            throw new InsufficientInventoryException(availableTotal);
        }

        int remaining = quantity;
        List<Long> reservedBatchIds = new ArrayList<>();

        for (InventoryBatch batch : batches) {
            if (remaining <= 0) break;

            int used = Math.min(batch.getQuantity(), remaining);
            batch.setQuantity(batch.getQuantity() - used);
            remaining -= used;

            if (used > 0) {
                reservedBatchIds.add(batch.getBatchId());
            }
        }

        repository.saveAll(batches);
        return reservedBatchIds;
    }

    public InventoryBatch getAnyBatch(Long productId) {
        return repository.findByProductIdOrderByExpiryDateAsc(productId)
                .stream()
                .findFirst()
                .orElseThrow();
    }
}
