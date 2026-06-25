package com.session20_bai5.service;

import com.session20_bai5.client.QrGeneratorClient;
import com.session20_bai5.dto.*;
import com.session20_bai5.entity.BookingItem;
import com.session20_bai5.entity.BookingOrder;
import com.session20_bai5.entity.FanAccount;
import com.session20_bai5.entity.TicketCategory;
import com.session20_bai5.repository.BookingOrderRepository;
import com.session20_bai5.repository.FanAccountRepository;
import com.session20_bai5.repository.TicketCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingOrderRepository bookingOrderRepository;
    private final TicketCategoryRepository ticketCategoryRepository;
    private final FanAccountRepository fanAccountRepository;
    private final QrGeneratorClient qrGeneratorClient;

    @Transactional
    public BookingOrderResponse checkout(String fanEmail, CheckoutRequest checkoutRequest) {
        FanAccount fan = fanAccountRepository.findByEmail(fanEmail)
                .orElseThrow(() -> new RuntimeException("Fan not found"));

        List<BookingItem> bookingItems = checkoutRequest.getItems()
                .stream()
                .map(item -> {
                    TicketCategory ticketCategory = ticketCategoryRepository.findById(item.getTicketCategoryId())
                            .orElseThrow(() -> new RuntimeException("Ticket category not found: " + item.getTicketCategoryId()));

                    if (ticketCategory.getRemainingQuantity() < item.getQuantity()) {
                        throw new RuntimeException("Not enough tickets for category: " + ticketCategory.getName());
                    }

                    ticketCategory.setRemainingQuantity(ticketCategory.getRemainingQuantity() - item.getQuantity());
                    ticketCategoryRepository.save(ticketCategory);

                    return BookingItem.builder()
                            .ticketCategory(ticketCategory)
                            .quantity(item.getQuantity())
                            .subTotal(ticketCategory.getPrice() * item.getQuantity())
                            .build();
                })
                .collect(Collectors.toList());

        double totalAmount = bookingItems.stream()
                .mapToDouble(BookingItem::getSubTotal)
                .sum();

        BookingOrder order = BookingOrder.builder()
                .fan(fan)
                .totalAmount(totalAmount)
                .status("PENDING_QR")
                .bookingItems(bookingItems)
                .build();

        BookingOrder savedOrder = bookingOrderRepository.save(order);

        bookingItems.stream()
                .peek(item -> item.setOrder(savedOrder))
                .forEach(item -> {});

        bookingOrderRepository.save(savedOrder);

        try {
            QrRequest qrRequest = QrRequest.builder()
                    .orderId(savedOrder.getId())
                    .fanEmail(fanEmail)
                    .build();

            QrResponse qrResponse = qrGeneratorClient.generateQrCode(qrRequest);
            savedOrder.setQrCodeUrl(qrResponse.getQrCodeUrl());
            savedOrder.setStatus("SUCCESS");
        } catch (Exception e) {
            savedOrder.setQrCodeUrl(null);
            savedOrder.setStatus("PENDING_QR");
        }

        bookingOrderRepository.save(savedOrder);

        return BookingOrderResponse.builder()
                .orderId(savedOrder.getId())
                .totalAmount(savedOrder.getTotalAmount())
                .qrCodeUrl(savedOrder.getQrCodeUrl())
                .status(savedOrder.getStatus())
                .build();
    }
}
