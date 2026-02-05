package com.koerber.inventory_service.exception;

public class InsufficientInventoryException extends RuntimeException {

    private final int availableQuantity;

    public InsufficientInventoryException(int availableQuantity) {
        super("Insufficient inventory");
        this.availableQuantity = availableQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }
}