package com.session20_bai5.controller;

import com.session20_bai5.dto.TicketCategoryDto;
import com.session20_bai5.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/concert/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @GetMapping("/available")
    public ResponseEntity<Map<String, List<TicketCategoryDto>>> getAvailableTickets() {
        return ResponseEntity.ok(ticketService.getAvailableTickets());
    }
}
