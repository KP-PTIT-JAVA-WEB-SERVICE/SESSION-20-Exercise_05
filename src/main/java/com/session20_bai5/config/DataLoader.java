package com.session20_bai5.config;

import com.session20_bai5.entity.Concert;
import com.session20_bai5.entity.FanAccount;
import com.session20_bai5.entity.TicketCategory;
import com.session20_bai5.repository.ConcertRepository;
import com.session20_bai5.repository.FanAccountRepository;
import com.session20_bai5.repository.TicketCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final FanAccountRepository fanAccountRepository;
    private final ConcertRepository concertRepository;
    private final TicketCategoryRepository ticketCategoryRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (fanAccountRepository.count() == 0) {
            FanAccount fan = FanAccount.builder()
                    .email("fan@gmail.com")
                    .password(passwordEncoder.encode("123456"))
                    .fullName("Nguyen Van Fan")
                    .role("FAN")
                    .build();
            fanAccountRepository.save(fan);

            Concert concert1 = Concert.builder()
                    .name("Sơn Tùng MTP - Sky Tour 2026")
                    .showDate(LocalDate.of(2026, 8, 15))
                    .location("Sân vận động Mỹ Đình, Hà Nội")
                    .build();
            concertRepository.save(concert1);

            Concert concert2 = Concert.builder()
                    .name("BlackPink World Tour - Hà Nội")
                    .showDate(LocalDate.of(2026, 9, 20))
                    .location("Sân vận động Quốc gia, Hà Nội")
                    .build();
            concertRepository.save(concert2);

            ticketCategoryRepository.save(TicketCategory.builder()
                    .concert(concert1).name("VVIP").price(5000000).remainingQuantity(50).build());
            ticketCategoryRepository.save(TicketCategory.builder()
                    .concert(concert1).name("VIP").price(3000000).remainingQuantity(100).build());
            ticketCategoryRepository.save(TicketCategory.builder()
                    .concert(concert1).name("GA").price(1000000).remainingQuantity(500).build());

            ticketCategoryRepository.save(TicketCategory.builder()
                    .concert(concert2).name("VVIP").price(8000000).remainingQuantity(30).build());
            ticketCategoryRepository.save(TicketCategory.builder()
                    .concert(concert2).name("VIP").price(5000000).remainingQuantity(80).build());
            ticketCategoryRepository.save(TicketCategory.builder()
                    .concert(concert2).name("GA").price(2000000).remainingQuantity(0).build());
        }
    }
}
