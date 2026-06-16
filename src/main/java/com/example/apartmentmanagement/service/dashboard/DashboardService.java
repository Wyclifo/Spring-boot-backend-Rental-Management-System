package com.example.apartmentmanagement.service.dashboard;

import com.example.apartmentmanagement.dto.dashboard.AccountantDashboardDTO;
import com.example.apartmentmanagement.dto.dashboard.AdminDashboardDTO;
import com.example.apartmentmanagement.dto.dashboard.TenantDashboardDTO;

public interface DashboardService {
    AdminDashboardDTO getAdminDashboard();

    AccountantDashboardDTO getAccountantDashboard();

    TenantDashboardDTO getTenantDashboard(Long tenantId);
}
