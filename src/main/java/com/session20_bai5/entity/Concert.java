package com.session20_bai5.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "concert")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Concert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "show_date")
    private LocalDate showDate;

    private String location;

    @OneToMany(mappedBy = "concert", cascade = CascadeType.ALL)
    private List<TicketCategory> ticketCategories;
}
