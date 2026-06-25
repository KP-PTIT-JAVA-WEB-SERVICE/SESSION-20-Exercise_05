package com.session20_bai5.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingOrderResponse {
    private Long orderId;
    private double totalAmount;
    private String qrCodeUrl;
    private String status;
}
