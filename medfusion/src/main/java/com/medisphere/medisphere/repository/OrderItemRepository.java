package com.medisphere.medisphere.repository;

import com.medisphere.medisphere.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
