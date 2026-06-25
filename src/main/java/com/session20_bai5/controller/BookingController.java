package com.session20_bai5.controller;

import com.session20_bai5.dto.BookingOrderResponse;
import com.session20_bai5.dto.CheckoutRequest;
import com.session20_bai5.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/concert/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/checkout")
    public ResponseEntity<BookingOrderResponse> checkout(@RequestBody CheckoutRequest request,
                                                         Authentication authentication) {
        return ResponseEntity.ok(bookingService.checkout(authentication.getName(), request));
    }
}
