package com.example.demo.jws_session18_bai5.config;

import com.example.demo.jws_session18_bai5.entity.Order;
import com.example.demo.jws_session18_bai5.entity.OrderStatus;
import com.example.demo.jws_session18_bai5.entity.Product;
import com.example.demo.jws_session18_bai5.entity.Role;
import com.example.demo.jws_session18_bai5.entity.User;
import com.example.demo.jws_session18_bai5.repository.OrderRepository;
import com.example.demo.jws_session18_bai5.repository.ProductRepository;
import com.example.demo.jws_session18_bai5.repository.UserRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            UserRepository userRepository,
            ProductRepository productRepository,
            OrderRepository orderRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }

            User admin = new User("admin", passwordEncoder.encode("admin123"), Role.ADMIN);
            User customer = new User("customer", passwordEncoder.encode("customer123"), Role.CUSTOMER);
            userRepository.save(admin);
            userRepository.save(customer);

            Product laptop = productRepository.save(new Product("Laptop", new BigDecimal("15000000.00")));
            Product mouse = productRepository.save(new Product("Wireless Mouse", new BigDecimal("350000.00")));
            productRepository.save(new Product("Keyboard", new BigDecimal("700000.00")));

            Order previousMonthOrder = new Order(customer, OrderStatus.COMPLETED, LocalDateTime.now().minusMonths(1));
            previousMonthOrder.addItem(laptop, 1, laptop.getPrice());
            orderRepository.save(previousMonthOrder);

            Order currentMonthOrder = new Order(customer, OrderStatus.PAID, LocalDateTime.now().minusDays(2));
            currentMonthOrder.addItem(mouse, 2, mouse.getPrice());
            orderRepository.save(currentMonthOrder);
        };
    }
}
