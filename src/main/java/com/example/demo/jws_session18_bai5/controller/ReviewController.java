package com.example.demo.jws_session18_bai5.controller;

import com.example.demo.jws_session18_bai5.dto.ReviewRequest;
import com.example.demo.jws_session18_bai5.dto.ReviewResponse;
import com.example.demo.jws_session18_bai5.service.ReviewService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/reviews")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ReviewResponse> addReview(
            @Valid @RequestBody ReviewRequest request,
            Authentication authentication
    ) {
        ReviewResponse response = reviewService.addReview(authentication.getName(), request);
        return ResponseEntity.created(URI.create("/api/products/" + response.productId() + "/reviews"))
                .body(response);
    }

    @GetMapping("/products/{id}/reviews")
    @PreAuthorize("isAuthenticated()")
    public List<ReviewResponse> getReviewsByProduct(@PathVariable Long id) {
        return reviewService.getReviewsByProduct(id);
    }
}
