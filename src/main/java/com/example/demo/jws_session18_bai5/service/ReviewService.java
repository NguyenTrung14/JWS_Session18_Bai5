package com.example.demo.jws_session18_bai5.service;

import com.example.demo.jws_session18_bai5.dto.ReviewRequest;
import com.example.demo.jws_session18_bai5.dto.ReviewResponse;
import com.example.demo.jws_session18_bai5.entity.OrderStatus;
import com.example.demo.jws_session18_bai5.entity.Product;
import com.example.demo.jws_session18_bai5.entity.Review;
import com.example.demo.jws_session18_bai5.entity.User;
import com.example.demo.jws_session18_bai5.exception.BadRequestException;
import com.example.demo.jws_session18_bai5.exception.ResourceNotFoundException;
import com.example.demo.jws_session18_bai5.repository.OrderRepository;
import com.example.demo.jws_session18_bai5.repository.ProductRepository;
import com.example.demo.jws_session18_bai5.repository.ReviewRepository;
import com.example.demo.jws_session18_bai5.repository.UserRepository;
import java.util.EnumSet;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    private static final EnumSet<OrderStatus> PURCHASED_STATUSES = EnumSet.of(
            OrderStatus.PAID,
            OrderStatus.COMPLETED
    );

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            UserRepository userRepository,
            ProductRepository productRepository,
            OrderRepository orderRepository
    ) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public ReviewResponse addReview(String username, ReviewRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        boolean purchased = orderRepository.existsPurchasedProduct(
                user.getId(),
                product.getId(),
                PURCHASED_STATUSES
        );
        if (!purchased) {
            throw new BadRequestException("Customer can only review products they have purchased");
        }

        if (reviewRepository.existsByUserIdAndProductId(user.getId(), product.getId())) {
            throw new BadRequestException("Customer has already reviewed this product");
        }

        Review review = new Review(user, product, request.rating(), request.comment());
        return ReviewResponse.from(reviewRepository.save(review));
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> getReviewsByProduct(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product not found");
        }
        return reviewRepository.findByProductIdOrderByCreatedDateDesc(productId)
                .stream()
                .map(ReviewResponse::from)
                .toList();
    }
}
