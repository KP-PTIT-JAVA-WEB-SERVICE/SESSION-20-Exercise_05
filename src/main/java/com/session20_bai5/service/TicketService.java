package com.session20_bai5.service;

import com.session20_bai5.dto.TicketCategoryDto;
import com.session20_bai5.repository.TicketCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketCategoryRepository ticketCategoryRepository;

    public Map<String, List<TicketCategoryDto>> getAvailableTickets() {
        return ticketCategoryRepository.findAll()
                .stream()
                .filter(tc -> tc.getRemainingQuantity() > 0)
                .map(tc -> TicketCategoryDto.builder()
                        .id(tc.getId())
                        .concertName(tc.getConcert().getName())
                        .categoryName(tc.getName())
                        .price(tc.getPrice())
                        .remainingQuantity(tc.getRemainingQuantity())
                        .build())
                .collect(Collectors.groupingBy(TicketCategoryDto::getConcertName));
    }
}
