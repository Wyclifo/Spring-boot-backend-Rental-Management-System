package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.invoice.InvoiceRequestDTO;
import com.example.apartmentmanagement.dto.invoice.InvoiceResponseDTO;

import java.util.List;

public interface InvoiceService {
    InvoiceResponseDTO generateInvoice(InvoiceRequestDTO dto);

    List<InvoiceResponseDTO> getAllInvoices();

    InvoiceResponseDTO getInvoiceById(Long id);

    InvoiceResponseDTO markAsPaid(Long id);

    void updateOverdueInvoices();
}
