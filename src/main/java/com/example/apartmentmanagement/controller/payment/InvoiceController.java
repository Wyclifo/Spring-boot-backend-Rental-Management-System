package com.example.apartmentmanagement.controller.payment;

import com.example.apartmentmanagement.dto.invoice.InvoiceRequestDTO;
import com.example.apartmentmanagement.dto.invoice.InvoiceResponseDTO;
import com.example.apartmentmanagement.service.domain.InvoiceService;
import com.example.apartmentmanagement.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {
    private final InvoiceService invoiceService;

    //  Generate invoice
    @PostMapping("/generate")
    public ApiResponse<InvoiceResponseDTO> generate(@RequestBody InvoiceRequestDTO dto) {
        InvoiceResponseDTO response = invoiceService.generateInvoice(dto);
        return new ApiResponse<>(
                true,
                "Invoice generated successfully",
                response
        );
    }

    // 📄 Get all invoices
    @GetMapping
    public ApiResponse<List<InvoiceResponseDTO>> getAll() {

        List<InvoiceResponseDTO> invoices = invoiceService.getAllInvoices();

        return new ApiResponse<>(
                true,
                "Invoices fetched successfully",
                invoices
        );
    }

    //  Get invoice by ID
    @GetMapping("/{id}")
    public ApiResponse<InvoiceResponseDTO> getById(@PathVariable Long id) {
        InvoiceResponseDTO invoice = invoiceService.getInvoiceById(id);
        return new ApiResponse<>(
                true,
                "Invoice retrieved successfully",
                invoice
        );
    }

    // Mark invoice as paid
    @PutMapping("/{id}/pay")
    public ApiResponse<InvoiceResponseDTO> markAsPaid(@PathVariable Long id) {

        InvoiceResponseDTO updated = invoiceService.markAsPaid(id);

        return new ApiResponse<>(
                true,
                "Invoice marked as paid successfully",
                updated
        );
    }

    // Update overdue invoices (scheduler trigger endpoint)
    @PostMapping("/update-overdue")
    public ApiResponse<String> updateOverdue() {
        invoiceService.updateOverdueInvoices();

        return new ApiResponse<>(
                true,
                "Overdue invoices updated successfully",
                "OK"
        );
    }
}
