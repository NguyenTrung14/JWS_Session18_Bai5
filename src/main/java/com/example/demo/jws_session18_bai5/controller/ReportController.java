package com.example.demo.jws_session18_bai5.controller;

import com.example.demo.jws_session18_bai5.dto.RevenueResponse;
import com.example.demo.jws_session18_bai5.service.ReportService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/revenue")
    @PreAuthorize("hasRole('ADMIN')")
    public List<RevenueResponse> getRevenue(@RequestParam(defaultValue = "month") String type) {
        return reportService.getRevenue(type);
    }
}
