package com.example.demo.jws_session18_bai5.dto;

import java.math.BigDecimal;

public record RevenueResponse(
        String period,
        BigDecimal totalRevenue
) {
}
