package com.example.apartmentmanagement.controller.dashboard;

import com.example.apartmentmanagement.dto.dashboard.AccountantDashboardDTO;
import com.example.apartmentmanagement.dto.dashboard.AdminDashboardDTO;
import com.example.apartmentmanagement.dto.dashboard.TenantDashboardDTO;
import com.example.apartmentmanagement.service.dashboard.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;

    // =========================
    // ADMIN DASHBOARD
    // =========================
    @PreAuthorize("hasAuthority('DASHBOARD_VIEW_ADMIN')")
    @GetMapping("/admin")
    public ResponseEntity<AdminDashboardDTO> getAdminDashboard() {
        return ResponseEntity.ok(dashboardService.getAdminDashboard());
    }

    // =========================
    // ACCOUNTANT DASHBOARD
    // =========================
    @PreAuthorize("hasAuthority('DASHBOARD_VIEW_ACCOUNTANT')")
    @GetMapping("/accountant")
    public ResponseEntity<AccountantDashboardDTO> getAccountantDashboard() {
        return ResponseEntity.ok(dashboardService.getAccountantDashboard());
    }

    // =========================
    // TENANT DASHBOARD
    // =========================
    @PreAuthorize("hasAuthority('DASHBOARD_VIEW_TENANT')")
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<TenantDashboardDTO> getTenantDashboard(
            @PathVariable Long tenantId
    ) {
        return ResponseEntity.ok(
                dashboardService.getTenantDashboard(tenantId)
        );
    }
}
