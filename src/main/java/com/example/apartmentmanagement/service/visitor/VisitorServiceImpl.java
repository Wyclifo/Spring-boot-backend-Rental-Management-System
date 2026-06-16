package com.example.apartmentmanagement.service.visitor;

import com.example.apartmentmanagement.dto.visitor.*;
import com.example.apartmentmanagement.enumnumbers.VisitorRiskLevel;
import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.model.User;
import com.example.apartmentmanagement.model.Visitor;
import com.example.apartmentmanagement.model.VisitorLog;
import com.example.apartmentmanagement.repository.TenantRepository;
import com.example.apartmentmanagement.repository.UserRepository;
import com.example.apartmentmanagement.repository.VisitorLogRepository;
import com.example.apartmentmanagement.repository.VisitorRepository;
import com.example.apartmentmanagement.service.ai.VisitorAnomalyService;
import com.example.apartmentmanagement.service.domain.VisitorService;
import com.example.apartmentmanagement.util.VisitorMapper;
import com.example.apartmentmanagement.util.qrcode.QRCodeUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static com.example.apartmentmanagement.util.VisitorValidationUtil.validateNationalId;
import static com.example.apartmentmanagement.util.VisitorValidationUtil.validatePhone;

@Service
@RequiredArgsConstructor
public class VisitorServiceImpl  implements VisitorService {
    private final VisitorRepository visitorRepository;
    private final VisitorLogRepository visitorLogRepository;
    private final TenantRepository tenantRepository;
    private final UserRepository userRepository;
    private final NotificationServiceimpl notificationService;
    private final VisitorAnomalyService anomalyService;


    @Override
    public VisitorResponseDTO registerVisitor(VisitorRequestDTO dto) {

        validatePhone(dto.getPhone());
        validateNationalId(dto.getNationalId());

        Visitor visitor = Visitor.builder()
                .visitorName(dto.getVisitorName())
                .phone(dto.getPhone())
                .nationalId(dto.getNationalId())
                .purpose(dto.getPurpose())
                .build();

        return VisitorMapper.toVisitorDTO(visitorRepository.save(visitor));
    }

    @Override

    public VisitorLogResponseDTO checkIn(VisitorLogRequestDTO dto) {

        Visitor visitor = visitorRepository.findById(dto.getVisitorId())
                .orElseThrow(() -> new RuntimeException("Visitor not found"));

        Tenant tenant = tenantRepository.findById(dto.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        VisitorLog log = VisitorLog.builder()
                .visitor(visitor)
                .tenant(tenant)
                .status(VisitorLog.VisitorLogStatus.PENDING)
                .checkIn(LocalDateTime.now())
                .build();

        VisitorLog saved = visitorLogRepository.save(log);

        // =========================
        //  AI ANOMALY DETECTION
        // =========================
        int score = anomalyService.calculateRiskScore(visitor.getId());
        VisitorRiskLevel level = anomalyService.classify(score);

        // =========================
        // ALERT IF SUSPICIOUS
        // =========================
        if (level == VisitorRiskLevel.HIGH || level == VisitorRiskLevel.CRITICAL) {

            notificationService.sendAlert(
                    "SUSPICIOUS VISITOR DETECTED: " + visitor.getVisitorName(),
                    tenant.getId()
            );
        }
        if (level == VisitorRiskLevel.HIGH || level == VisitorRiskLevel.CRITICAL) {

            notificationService.sendToAdmin(
                    VisitorNotificationDTO.builder()
                            .visitorId(visitor.getId())
                            .tenantId(tenant.getId())
                            .status(level.name())
                            .message("SUSPICIOUS VISITOR DETECTED: " + visitor.getVisitorName()
                                    + " | Score: " + score)
                            .eventType(VisitorEventType.CHECK_IN)
                            .build()
            );
        }
        return VisitorMapper.toVisitorLogDTO(saved);
    }
    @Override
    public VisitorLogResponseDTO approveVisitor(Long logId, Long approvedById) {

        VisitorLog log = visitorLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Log not found"));

        User user = userRepository.findById(approvedById)
                .orElseThrow(() -> new RuntimeException("User not found"));

        log.setStatus(VisitorLog.VisitorLogStatus.APPROVED);
        log.setApprovedBy(user);

        VisitorLog saved = visitorLogRepository.save(log);

        notify(saved,
                VisitorEventType.APPROVED,
                "Visitor approved");

        return VisitorMapper.toVisitorLogDTO(saved);
    }
    @Override
    public VisitorLogResponseDTO denyVisitor(Long logId, Long approvedById) {

        VisitorLog log = visitorLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Log not found"));

        User user = userRepository.findById(approvedById)
                .orElseThrow(() -> new RuntimeException("User not found"));

        log.setStatus(VisitorLog.VisitorLogStatus.DENIED);
        log.setApprovedBy(user);

        VisitorLog saved = visitorLogRepository.save(log);

        notify(saved,
                VisitorEventType.DENIED,
                "Visitor denied");
        return VisitorMapper.toVisitorLogDTO(saved);
    }
    @Override

    public VisitorLogResponseDTO checkOut(CheckOutDTO dto) {

        VisitorLog log = visitorLogRepository.findById(dto.getLogId())
                .orElseThrow(() -> new RuntimeException("Log not found"));

        log.setCheckOut(LocalDateTime.now());

        VisitorLog saved = visitorLogRepository.save(log);

        notify(saved,
                VisitorEventType.CHECK_OUT,
                "Visitor checked out");

        return VisitorMapper.toVisitorLogDTO(saved);
    }
    @Override
    public List<VisitorLogResponseDTO> getVisitorHistory(Long visitorId) {
        return visitorLogRepository.findByVisitorId(visitorId)
                .stream()
                .map(VisitorMapper::toVisitorLogDTO)
                .toList();
    }
    @Override
    public byte[] generateVisitorQr(Long logId) {

        VisitorLog log = visitorLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Log not found"));

        String qrData = "VISITOR_ID:" + log.getVisitor().getId()
                + "|LOG_ID:" + log.getId()
                + "|STATUS:" + log.getStatus();

        return QRCodeUtil.generateQRCode(qrData);
    }

    @Override

    public VisitorLogResponseDTO checkInByQr(Long logId) {

        VisitorLog log = visitorLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Log not found"));

        log.setCheckIn(LocalDateTime.now());
        log.setStatus(VisitorLog.VisitorLogStatus.APPROVED);

        VisitorLog saved = visitorLogRepository.save(log);

        notify(saved,
                VisitorEventType.QR_CHECK_IN,
                "Visitor QR check-in successful");

        return VisitorMapper.toVisitorLogDTO(saved);
    }
    private void notify(VisitorLog log, VisitorEventType eventType, String message) {

        notificationService.sendVisitorUpdate(
                VisitorNotificationDTO.builder()
                        .message(message)
                        .visitorId(log.getVisitor().getId())
                        .tenantId(log.getTenant().getId())
                        .status(log.getStatus().name())
                        .eventType(eventType)
                        .build()
        );
    }
}
