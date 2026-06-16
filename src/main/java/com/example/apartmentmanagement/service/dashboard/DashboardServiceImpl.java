package com.example.apartmentmanagement.service.dashboard;

import com.example.apartmentmanagement.dto.dashboard.AccountantDashboardDTO;
import com.example.apartmentmanagement.dto.dashboard.AdminDashboardDTO;
import com.example.apartmentmanagement.dto.dashboard.TenantDashboardDTO;
import com.example.apartmentmanagement.model.Complaint;
import com.example.apartmentmanagement.model.Lease;
import com.example.apartmentmanagement.model.Unit;
import com.example.apartmentmanagement.repository.*;
import com.example.apartmentmanagement.util.dasgboard.DashboardFinanceUtil;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl  implements DashboardService{
    private final PaymentRepository paymentRepository;
    private final ExpenseRepository expenseRepository;
    private final InvoiceRepository invoiceRepository;

    private final UnitRepository unitRepository;
    private final ComplaintRepository complaintRepository;
    private final MaintenanceRepository maintenanceRepository;
    private final LeaseRepository leaseRepository;
    private final VisitorRepository visitorRepository;

    // =========================
    // ADMIN DASHBOARD
    // =========================
    @Override
    public AdminDashboardDTO getAdminDashboard() {

        return AdminDashboardDTO.builder()
                .totalUnits(unitRepository.count())
                .occupiedUnits(unitRepository.countByStatus(Unit.UnitStatus.OCCUPIED))
                .vacantUnits(unitRepository.countByStatus(Unit.UnitStatus.VACANT))
                .monthlyRevenue(paymentRepository.getMonthlyRevenue())
                .outstandingRent(invoiceRepository.getOutstandingInvoices())
                .openComplaints(
                        complaintRepository.countByStatus(Complaint.ComplaintStatus.OPEN)
                )
                .openMaintenanceRequests(
                        maintenanceRepository.count()
                )
                .build();
    }

    // =========================
    // ACCOUNTANT DASHBOARD
    // =========================
    @Override
    public AccountantDashboardDTO getAccountantDashboard() {

        BigDecimal revenue = paymentRepository.getMonthlyRevenue();
        BigDecimal expenses = expenseRepository.getMonthlyExpenses();

        return AccountantDashboardDTO.builder()
                .todaysCollections(BigDecimal.ZERO)
                .monthlyRevenue(revenue)
                .outstandingInvoices(invoiceRepository.getOutstandingInvoices())
                .expenses(expenses)
                .profitOrLoss(
                        DashboardFinanceUtil.calculateProfitOrLoss(revenue, expenses)
                )
                .build();
    }

    // =========================
    // TENANT DASHBOARD
    // =========================
    @Override
    public TenantDashboardDTO getTenantDashboard(Long tenantId) {

        Lease lease = leaseRepository
                .findTopByTenantIdOrderByIdDesc(tenantId)
                .orElseThrow(() -> new RuntimeException("No lease found for tenant"));

        return TenantDashboardDTO.builder()
                .leaseId(lease.getId())
                .leaseStart(lease.getStartDate())
                .leaseEnd(lease.getEndDate())
                .outstandingBalance(BigDecimal.ZERO) // replace with rent logic later
                .recentPayments(
                        paymentRepository.countByInvoice_Lease_Id(lease.getId())
                )
                .maintenanceRequests(
                        maintenanceRepository.countByTenantId(tenantId)
                )
                .visitors(
                        visitorRepository.countByTenant_Id(tenantId)
                )
                .build();
    }
}
