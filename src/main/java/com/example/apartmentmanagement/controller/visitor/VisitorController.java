package com.example.apartmentmanagement.controller.visitor;

import com.example.apartmentmanagement.dto.visitor.*;
import com.example.apartmentmanagement.model.VisitorLog;
import com.example.apartmentmanagement.repository.VisitorLogRepository;
import com.example.apartmentmanagement.service.domain.VisitorService;
import com.example.apartmentmanagement.service.receipts.VisitorPassPdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visitors")
@RequiredArgsConstructor
public class VisitorController {
    private final VisitorService visitorService;
    private final VisitorPassPdfService visitorPassPdfService;
    private final VisitorLogRepository visitorLogRepository;

    // =========================
    // REGISTER VISITOR
    // =========================
    @PreAuthorize("hasAuthority('VISITOR_REGISTER')")
    @PostMapping
    public ResponseEntity<VisitorResponseDTO> register(@RequestBody VisitorRequestDTO dto) {
        return ResponseEntity.ok(visitorService.registerVisitor(dto));
    }

    // =========================
    // CHECK-IN
    // =========================
    @PreAuthorize("hasAuthority('VISITOR_CHECKIN')")
    @PostMapping("/check-in")
    public ResponseEntity<VisitorLogResponseDTO> checkIn(@RequestBody VisitorLogRequestDTO dto) {
        return ResponseEntity.ok(visitorService.checkIn(dto));
    }

    // =========================
    // APPROVE VISITOR
    // =========================

    @PreAuthorize("hasAuthority('VISITOR_APPROVE')")
    @PutMapping("/{logId}/approve")
    public ResponseEntity<VisitorLogResponseDTO> approve(
            @PathVariable Long logId,
            @RequestParam Long approvedById
    ) {
        return ResponseEntity.ok(visitorService.approveVisitor(logId, approvedById));
    }

    // =========================
    // DENY VISITOR
    // =========================
    @PreAuthorize("hasAuthority('VISITOR_DENY')")
    @PutMapping("/{logId}/deny")
    public ResponseEntity<VisitorLogResponseDTO> deny(
            @PathVariable Long logId,
            @RequestParam Long approvedById
    ) {
        return ResponseEntity.ok(visitorService.denyVisitor(logId, approvedById));
    }

    // =========================
    // CHECK-OUT
    // =========================
    @PreAuthorize("hasAuthority('VISITOR_CHECKOUT')")
    @PutMapping("/check-out")
    public ResponseEntity<VisitorLogResponseDTO> checkOut(@RequestBody CheckOutDTO dto) {
        return ResponseEntity.ok(visitorService.checkOut(dto));
    }

    // =========================
    // HISTORY
    // =========================
    @PreAuthorize("hasAuthority('VISITOR_VIEW_HISTORY')")
    @GetMapping("/history/{visitorId}")
    public ResponseEntity<List<VisitorLogResponseDTO>> history(@PathVariable Long visitorId) {
        return ResponseEntity.ok(visitorService.getVisitorHistory(visitorId));
    }

    // =========================
    // PDF PASS
    // =========================
    @PreAuthorize("hasAuthority('VISITOR_GENERATE_PASS')")
    @GetMapping("/pass/{logId}")
    public ResponseEntity<byte[]> generatePass(@PathVariable Long logId) {

        VisitorLog log = visitorLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Log not found"));

        byte[] pdf = visitorPassPdfService.generateVisitorPass(log);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=visitor-pass.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    // =========================
    // QR GENERATION
    // =========================
    @PreAuthorize("hasAuthority('VISITOR_QR_GENERATE')")
    @GetMapping("/qr/{logId}")
    public ResponseEntity<byte[]> getQr(@PathVariable Long logId) {
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(visitorService.generateVisitorQr(logId));
    }

    // =========================
    // QR CHECK-IN
    // =========================
    @PreAuthorize("hasAuthority('VISITOR_QR_CHECKIN')")
    @PostMapping("/check-in/qr/{logId}")
    public ResponseEntity<VisitorLogResponseDTO> qrCheckIn(@PathVariable Long logId) {
        return ResponseEntity.ok(visitorService.checkInByQr(logId));
    }
}
