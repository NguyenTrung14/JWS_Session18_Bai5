package com.example.demo.jws_session18_bai5.service;

import com.example.demo.jws_session18_bai5.dto.RevenueResponse;
import com.example.demo.jws_session18_bai5.entity.Order;
import com.example.demo.jws_session18_bai5.entity.OrderStatus;
import com.example.demo.jws_session18_bai5.repository.OrderRepository;
import java.math.BigDecimal;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReportService {

    private static final EnumSet<OrderStatus> REVENUE_STATUSES = EnumSet.of(
            OrderStatus.PAID,
            OrderStatus.COMPLETED
    );

    private final OrderRepository orderRepository;

    public ReportService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public List<RevenueResponse> getRevenue(String type) {
        RevenueType revenueType = RevenueType.from(type);
        Map<String, BigDecimal> revenueByPeriod = new TreeMap<>();

        for (Order order : orderRepository.findByStatusIn(REVENUE_STATUSES)) {
            String period = revenueType.format(order.getCreatedDate());
            revenueByPeriod.merge(period, order.getTotalAmount(), BigDecimal::add);
        }

        return revenueByPeriod.entrySet()
                .stream()
                .map(entry -> new RevenueResponse(entry.getKey(), entry.getValue()))
                .toList();
    }
}
