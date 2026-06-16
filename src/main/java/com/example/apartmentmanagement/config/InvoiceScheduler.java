package com.example.apartmentmanagement.config;

import com.example.apartmentmanagement.model.Invoice;
import com.example.apartmentmanagement.model.Lease;
import com.example.apartmentmanagement.repository.InvoiceRepository;
import com.example.apartmentmanagement.repository.LeaseRepository;
import com.example.apartmentmanagement.util.InvoiceNumberUtil;
import com.example.apartmentmanagement.util.LateFeeCalculatorUtil;
import com.example.apartmentmanagement.util.RentProrationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Component
@RequiredArgsConstructor
public class InvoiceScheduler {
    private final LeaseRepository leaseRepository;
    private final InvoiceRepository invoiceRepository;

    // Runs daily
    @Scheduled(cron = "0 5 0 * * *")
    public void generateMonthlyInvoices() {

        List<Lease> activeLeases = leaseRepository.findByLeaseStatus(Lease.LeaseStatus.ACTIVE);

        YearMonth currentMonth = YearMonth.now();
        LocalDate startOfMonth = currentMonth.atDay(1);
        LocalDate endOfMonth = currentMonth.atEndOfMonth();

        for (Lease lease : activeLeases) {

            // Prevent duplicate invoice
            boolean exists = invoiceRepository
                    .findByLeaseIdAndDueDateBetween(
                            lease.getId(),
                            startOfMonth,
                            endOfMonth
                    )
                    .isPresent();

            if (exists) continue;

            BigDecimal baseRent = lease.getUnit().getMonthlyRent();

            //  1. PRORATION RULE
            BigDecimal finalRent = RentProrationUtil.calculateProratedRent(
                    baseRent,
                    lease.getStartDate()
            );

            //  2. OPTIONAL PRE-APPLIED LATE FEE (usually zero at generation)
            BigDecimal lateFee = LateFeeCalculatorUtil.calculateLateFee(
                    finalRent,
                    currentMonth.atDay(5), // due date
                    LocalDate.now()
            );

            Invoice invoice = new Invoice();
            invoice.setLease(lease);
            invoice.setInvoiceNumber(InvoiceNumberUtil.generateInvoiceNumber());
            invoice.setAmount(finalRent.add(lateFee));

            // due date = 5th of next month
            invoice.setDueDate(currentMonth.plusMonths(1).atDay(5));

            invoice.setStatus(Invoice.InvoiceStatus.PENDING);

            invoiceRepository.save(invoice);
        }
    }
}
