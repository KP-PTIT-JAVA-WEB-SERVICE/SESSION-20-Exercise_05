package com.session20_bai5.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ticket_category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concert_id", nullable = false)
    private Concert concert;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private double price;

    @Column(name = "remaining_quantity", nullable = false)
    private int remainingQuantity;
}
