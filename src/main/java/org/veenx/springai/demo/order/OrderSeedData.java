package org.veenx.springai.demo.order;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class OrderSeedData {

    @Bean
    CommandLineRunner seedOrders(OrderRepository repository) {
        return args -> {
            repository.save(new Order("BC-48291", "Deluxe Espresso Machine", "DELIVERED",
                    LocalDate.of(2026, 6, 1), LocalDate.of(2026, 6, 3), "rita@example.com"));
            repository.save(new Order("BC-10233", "Wireless Headphones", "IN_TRANSIT",
                    LocalDate.of(2026, 6, 14), LocalDate.of(2026, 6, 19), "sam@example.com"));
            repository.save(new Order("BC-77510", "Standing Desk", "PROCESSING",
                    LocalDate.of(2026, 6, 16), LocalDate.of(2026, 6, 24), "lena@example.com"));
        };
    }
}
