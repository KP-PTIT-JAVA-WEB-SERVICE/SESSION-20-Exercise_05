package com.session20_bai5.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QrRequest {
    private Long orderId;
    private String fanEmail;
}
