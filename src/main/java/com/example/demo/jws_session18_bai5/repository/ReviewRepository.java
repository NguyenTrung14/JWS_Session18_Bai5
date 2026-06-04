package com.example.demo.jws_session18_bai5.repository;

import com.example.demo.jws_session18_bai5.entity.Review;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByProductIdOrderByCreatedDateDesc(Long productId);

    boolean existsByUserIdAndProductId(Long userId, Long productId);
}
