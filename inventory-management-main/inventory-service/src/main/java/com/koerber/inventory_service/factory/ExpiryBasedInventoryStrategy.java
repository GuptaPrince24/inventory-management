package com.koerber.inventory_service.factory;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Component;

import com.koerber.inventory_service.entity.InventoryBatch;

@Component
public class ExpiryBasedInventoryStrategy implements InventoryStrategy {

    @Override
    public List<InventoryBatch> sort(List<InventoryBatch> batches) {
        return batches.stream()
                .sorted(Comparator.comparing(InventoryBatch::getExpiryDate))
                .toList();
    }
}
