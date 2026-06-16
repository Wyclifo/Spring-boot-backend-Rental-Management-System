package com.example.apartmentmanagement.controller.visitor;

import com.example.apartmentmanagement.dto.visitor.*;
import com.example.apartmentmanagement.model.VisitorLog;
import com.example.apartmentmanagement.repository.VisitorLogRepository;
import com.example.apartmentmanagement.service.domain.VisitorService;
import com.example.apartmentmanagement.service.receipts.VisitorPassPdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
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
    @PostMapping
    public ResponseEntity<VisitorResponseDTO> register(@RequestBody VisitorRequestDTO dto) {
        return ResponseEntity.ok(visitorService.registerVisitor(dto));
    }

    // =========================
    // CHECK-IN
    // =========================
    @PostMapping("/check-in")
    public ResponseEntity<VisitorLogResponseDTO> checkIn(@RequestBody VisitorLogRequestDTO dto) {
        return ResponseEntity.ok(visitorService.checkIn(dto));
    }

    // =========================
    // APPROVE VISITOR
    // =========================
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
    @PutMapping("/check-out")
    public ResponseEntity<VisitorLogResponseDTO> checkOut(@RequestBody CheckOutDTO dto) {
        return ResponseEntity.ok(visitorService.checkOut(dto));
    }

    // =========================
    // HISTORY
    // =========================
    @GetMapping("/history/{visitorId}")
    public ResponseEntity<List<VisitorLogResponseDTO>> history(@PathVariable Long visitorId) {
        return ResponseEntity.ok(visitorService.getVisitorHistory(visitorId));
    }

    // =========================
    // PDF PASS
    // =========================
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
    @GetMapping("/qr/{logId}")
    public ResponseEntity<byte[]> getQr(@PathVariable Long logId) {
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(visitorService.generateVisitorQr(logId));
    }

    // =========================
    // QR CHECK-IN
    // =========================
    @PostMapping("/check-in/qr/{logId}")
    public ResponseEntity<VisitorLogResponseDTO> qrCheckIn(@PathVariable Long logId) {
        return ResponseEntity.ok(visitorService.checkInByQr(logId));
    }
}
