package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByInvoiceId(Long invoiceId);

    Optional<Payment> findByReference(String reference);

    @Query("""
SELECT COALESCE(SUM(i.amount - 
    COALESCE((
        SELECT SUM(p.amount)
        FROM Payment p
        WHERE p.invoice = i
    ),0)
),0)
FROM Invoice i
""")
    BigDecimal getTrueOutstanding();


    @Query("""
SELECT COALESCE(SUM(p.amount),0)
FROM Payment p
WHERE p.status = com.example.apartmentmanagement.model.Payment.PaymentStatus.SUCCESS
""")
    BigDecimal getMonthlyRevenue();
    long countByInvoice_Lease_Id(Long leaseId);
}
