package com.koerber.order_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.koerber.order_service.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}