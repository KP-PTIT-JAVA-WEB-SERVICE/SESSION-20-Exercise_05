package com.session20_bai5.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingItemRequest {
    private Long ticketCategoryId;
    private int quantity;
}
