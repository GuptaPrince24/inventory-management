package com.koerber.inventory_service.service;

import com.koerber.inventory_service.entity.InventoryBatch;
import com.koerber.inventory_service.exception.InsufficientInventoryException;
import com.koerber.inventory_service.repository.InventoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private InventoryRepository repository;

    @InjectMocks
    private InventoryService inventoryService;

    @Test
    void shouldReserveInventoryFromEarliestExpiryFirst() {

        InventoryBatch b1 = new InventoryBatch(
                1L, 1005L, "Smartwatch", 10, LocalDate.of(2026, 3, 31)
        );
        InventoryBatch b2 = new InventoryBatch(
                2L, 1005L, "Smartwatch", 20, LocalDate.of(2026, 5, 30)
        );

        when(repository.findByProductIdOrderByExpiryDateAsc(1005L))
                .thenReturn(List.of(b1, b2));

        List<Long> reserved = inventoryService.reserveInventory(1005L, 15);

        assertEquals(List.of(1L, 2L), reserved);
        assertEquals(0, b1.getQuantity());
        assertEquals(15, b2.getQuantity());

        verify(repository).saveAll(anyList());
    }

    @Test
    void shouldThrowExceptionWhenInventoryIsInsufficient() {

        InventoryBatch batch = new InventoryBatch(
                1L, 1005L, "Smartwatch", 5, LocalDate.now()
        );

        when(repository.findByProductIdOrderByExpiryDateAsc(1005L))
                .thenReturn(List.of(batch));

        InsufficientInventoryException ex =
                assertThrows(
                        InsufficientInventoryException.class,
                        () -> inventoryService.reserveInventory(1005L, 10)
                );

        assertEquals(5, ex.getAvailableQuantity());
        verify(repository, never()).saveAll(any());
    }
}