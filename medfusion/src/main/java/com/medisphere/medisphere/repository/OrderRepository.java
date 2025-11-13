package com.medisphere.medisphere.repository;

import com.medisphere.medisphere.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
