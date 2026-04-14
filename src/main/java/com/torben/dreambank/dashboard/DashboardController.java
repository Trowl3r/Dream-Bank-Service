package com.torben.dreambank.dashboard;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.torben.dreambank.dashboard.dto.DashboardDTO;

import lombok.RequiredArgsConstructor;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping("/{userId}")
    public DashboardDTO getMethodName(@PathVariable UUID userId) {
        return dashboardService.geDashboard(userId);
    }

}
