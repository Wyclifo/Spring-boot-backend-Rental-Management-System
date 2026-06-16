package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.invoice.InvoiceRequestDTO;
import com.example.apartmentmanagement.dto.invoice.InvoiceResponseDTO;
import com.example.apartmentmanagement.model.Invoice;
import com.example.apartmentmanagement.model.Lease;
import com.example.apartmentmanagement.repository.InvoiceRepository;
import com.example.apartmentmanagement.repository.LeaseRepository;
import com.example.apartmentmanagement.service.domain.InvoiceService;
import com.example.apartmentmanagement.util.InvoiceNumberUtil;
import com.example.apartmentmanagement.util.LateFeeCalculatorUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final LeaseRepository leaseRepository;




    @Override
    public InvoiceResponseDTO generateInvoice(InvoiceRequestDTO dto) {

        Lease lease = leaseRepository.findById(dto.getLeaseId())
                .orElseThrow(() -> new RuntimeException("Lease not found"));

        Invoice invoice = new Invoice();
        invoice.setLease(lease);
        invoice.setAmount(dto.getAmount());
        invoice.setDueDate(dto.getDueDate());
        invoice.setInvoiceNumber(InvoiceNumberUtil.generateInvoiceNumber());

        invoice = invoiceRepository.save(invoice);

        return mapToDTO(invoice);
    }

    @Override
    public List<InvoiceResponseDTO> getAllInvoices() {
        return invoiceRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public InvoiceResponseDTO getInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        return mapToDTO(invoice);
    }

    @Override
    public InvoiceResponseDTO markAsPaid(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        invoice.setStatus(Invoice.InvoiceStatus.PAID);

        return mapToDTO(invoiceRepository.save(invoice));
    }

    @Override
    public void updateOverdueInvoices() {

        List<Invoice> invoices = invoiceRepository
                .findByDueDateBeforeAndStatus(LocalDate.now(), Invoice.InvoiceStatus.PENDING);

        for (Invoice invoice : invoices) {

            invoice.setStatus(Invoice.InvoiceStatus.OVERDUE);

            var penalty = LateFeeCalculatorUtil.calculateLateFee(
                    invoice.getAmount(),
                    invoice.getDueDate(),
                    LocalDate.now()
            );

            // You can extend model later: invoice.setPenalty(penalty);


            invoice.setAmount(invoice.getAmount().add(penalty));
            invoiceRepository.save(invoice);
        }
    }

    private InvoiceResponseDTO mapToDTO(Invoice invoice) {
        InvoiceResponseDTO dto = new InvoiceResponseDTO();
        dto.setId(invoice.getId());
        dto.setInvoiceNumber(invoice.getInvoiceNumber());
        dto.setLeaseId(invoice.getLease().getId());
        dto.setAmount(invoice.getAmount());
        dto.setDueDate(invoice.getDueDate());
        dto.setStatus(invoice.getStatus());
        dto.setCreatedAt(invoice.getCreatedAt());
        return dto;
    }
}
