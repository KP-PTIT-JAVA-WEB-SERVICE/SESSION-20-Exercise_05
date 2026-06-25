package com.session20_bai5.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketCategoryDto {
    private Long id;
    private String concertName;
    private String categoryName;
    private double price;
    private int remainingQuantity;
}
