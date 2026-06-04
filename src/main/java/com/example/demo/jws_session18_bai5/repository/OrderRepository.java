package com.example.demo.jws_session18_bai5.repository;

import com.example.demo.jws_session18_bai5.entity.Order;
import com.example.demo.jws_session18_bai5.entity.OrderStatus;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("""
            select count(o) > 0
            from CustomerOrder o
            join o.items i
            where o.user.id = :userId
              and i.product.id = :productId
              and o.status in :statuses
            """)
    boolean existsPurchasedProduct(
            @Param("userId") Long userId,
            @Param("productId") Long productId,
            @Param("statuses") Collection<OrderStatus> statuses
    );

    List<Order> findByStatusIn(Collection<OrderStatus> statuses);
}
