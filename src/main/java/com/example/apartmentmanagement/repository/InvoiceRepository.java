package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);

    List<Invoice> findByStatus(Invoice.InvoiceStatus status);

    List<Invoice> findByDueDateBeforeAndStatus(LocalDate date, Invoice.InvoiceStatus status);
    Optional<Invoice> findByLeaseIdAndDueDateBetween(
            Long leaseId,
            LocalDate startDate,
            LocalDate endDate
    );




    List<Invoice> findByLeaseId(Long leaseId);


    // Optional: Monthly revenue (paid invoices only)
    @Query("""
        SELECT COALESCE(SUM(i.amount),0)
        FROM Invoice i
        WHERE i.status = com.example.apartmentmanagement.model.Invoice.InvoiceStatus.PAID
    """)
    BigDecimal getMonthlyRevenue();

    @Query("""
    SELECT COALESCE(SUM(i.amount),0)
    FROM Invoice i
    WHERE i.status IN (
        com.example.apartmentmanagement.model.Invoice.InvoiceStatus.PENDING,
        com.example.apartmentmanagement.model.Invoice.InvoiceStatus.OVERDUE
    )
""")
    BigDecimal getOutstandingInvoices();


}
