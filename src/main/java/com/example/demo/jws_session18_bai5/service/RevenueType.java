package com.example.demo.jws_session18_bai5.service;

import com.example.demo.jws_session18_bai5.exception.BadRequestException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public enum RevenueType {
    DAY,
    MONTH,
    YEAR;

    private static final DateTimeFormatter DAY_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");
    private static final DateTimeFormatter YEAR_FORMATTER = DateTimeFormatter.ofPattern("yyyy");

    public static RevenueType from(String value) {
        if (value == null || value.isBlank()) {
            return MONTH;
        }
        try {
            return RevenueType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException("type must be one of: day, month, year");
        }
    }

    public String format(LocalDateTime createdDate) {
        return switch (this) {
            case DAY -> createdDate.format(DAY_FORMATTER);
            case MONTH -> createdDate.format(MONTH_FORMATTER);
            case YEAR -> createdDate.format(YEAR_FORMATTER);
        };
    }
}
