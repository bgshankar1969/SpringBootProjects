package com.shaanssoft.OrderProcessing.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "order_tbl")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String userEmail;
    private String status; //PENDING, PROCESSING, COMPLETED
    private LocalDateTime orderedAt;

    @PrePersist
    public void prePersist() {
        this.status = "PENDING";
        this.orderedAt = LocalDateTime.now();
    }
}
