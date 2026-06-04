package com.example.demo.jws_session18_bai5.dto;

import com.example.demo.jws_session18_bai5.entity.Review;
import java.time.LocalDateTime;

public record ReviewResponse(
        Long id,
        Long userId,
        String username,
        Long productId,
        int rating,
        String comment,
        LocalDateTime createdDate
) {
    public static ReviewResponse from(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getUser().getId(),
                review.getUser().getUsername(),
                review.getProduct().getId(),
                review.getRating(),
                review.getComment(),
                review.getCreatedDate()
        );
    }
}
