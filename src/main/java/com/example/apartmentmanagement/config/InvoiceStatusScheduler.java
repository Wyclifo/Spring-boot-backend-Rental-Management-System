package com.example.apartmentmanagement.config;

import com.example.apartmentmanagement.model.Invoice;
import com.example.apartmentmanagement.repository.InvoiceRepository;
import com.example.apartmentmanagement.util.BillingDateUtil;
import com.example.apartmentmanagement.util.LateFeeCalculatorUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class InvoiceStatusScheduler {

    private final InvoiceRepository invoiceRepository;

    // runs daily
    @Scheduled(cron = "0 10 0 * * *")
    public void updateInvoiceStatuses() {

        List<Invoice> pendingInvoices = invoiceRepository.findByStatus(Invoice.InvoiceStatus.PENDING);
        LocalDate today = LocalDate.now();

        for (Invoice invoice : pendingInvoices) {

            // Still within grace period → do nothing
            if (BillingDateUtil.isWithinGracePeriod(invoice.getDueDate(), today)) {
                continue;
            }

            //  Overdue
            if (BillingDateUtil.isOverdue(invoice.getDueDate(), today)) {

                invoice.setStatus(Invoice.InvoiceStatus.OVERDUE);

                //  Apply live penalty
                var penalty = LateFeeCalculatorUtil.calculateLateFee(
                        invoice.getAmount(),
                        invoice.getDueDate(),
                        today
                );

                invoice.setAmount(invoice.getAmount().add(penalty));

                invoiceRepository.save(invoice);
            }
        }
    }
}
