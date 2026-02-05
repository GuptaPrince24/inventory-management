package com.koerber.inventory_service.factory;

import java.util.List;

import com.koerber.inventory_service.entity.InventoryBatch;

public interface InventoryStrategy {
    List<InventoryBatch> sort(List<InventoryBatch> batches);
}
