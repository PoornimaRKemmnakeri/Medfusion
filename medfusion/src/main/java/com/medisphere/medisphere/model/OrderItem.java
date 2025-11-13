package com.medisphere.medisphere.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="order_items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OrderItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Medicine medicine;
    private Integer quantity;
}
