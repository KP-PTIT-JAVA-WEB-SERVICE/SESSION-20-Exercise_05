package com.session20_bai5.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "fan_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FanAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name")
    private String fullName;

    @Column(nullable = false)
    private String role;

    @OneToMany(mappedBy = "fan", cascade = CascadeType.ALL)
    private List<AuthSession> authSessions;

    @OneToMany(mappedBy = "fan", cascade = CascadeType.ALL)
    private List<BookingOrder> bookingOrders;
}
