package com.example.demo.jws_session18_bai5.repository;

import com.example.demo.jws_session18_bai5.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
