package com.koerber.inventory_service.factory;

import org.springframework.stereotype.Component;

@Component
public class InventoryStrategyFactory {

    private final InventoryStrategy expiryStrategy;

    public InventoryStrategyFactory(ExpiryBasedInventoryStrategy expiryStrategy) {
        this.expiryStrategy = expiryStrategy;
    }

    public InventoryStrategy getStrategy() {
        return expiryStrategy;
    }
}
