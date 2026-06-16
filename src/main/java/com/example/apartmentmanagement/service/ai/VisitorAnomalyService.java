package com.example.apartmentmanagement.service.ai;

import com.example.apartmentmanagement.enumnumbers.VisitorRiskLevel;
import com.example.apartmentmanagement.model.VisitorLog;
import com.example.apartmentmanagement.repository.VisitorLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitorAnomalyService {

    private final VisitorLogRepository visitorLogRepository;

    public int calculateRiskScore(Long visitorId) {

        int score = 0;

        List<VisitorLog> logs = visitorLogRepository.findByVisitorId(visitorId);

        // =========================
        // 1. FREQUENT VISITS
        // =========================
        long visitsLast24h = logs.stream()
                .filter(l -> l.getCheckIn() != null &&
                        l.getCheckIn().isAfter(LocalDateTime.now().minusHours(24)))
                .count();

        if (visitsLast24h > 3) score += 40;

        // =========================
        // 2. DENIED HISTORY
        // =========================
        long denied = logs.stream()
                .filter(l -> l.getStatus().name().equals("DENIED"))
                .count();

        score += (int) (denied * 25);

        // =========================
        // 3. NO PURPOSE / SUSPICIOUS PURPOSE
        // =========================
        boolean missingPurpose = logs.stream()
                .anyMatch(l -> l.getVisitor().getPurpose() == null
                        || l.getVisitor().getPurpose().isBlank());

        if (missingPurpose) score += 20;

        // =========================
        // 4. ODD HOURS (10PM - 5AM)
        // =========================
        boolean oddHours = logs.stream()
                .anyMatch(l -> {
                    if (l.getCheckIn() == null) return false;
                    int hour = l.getCheckIn().getHour();
                    return hour >= 22 || hour <= 5;
                });

        if (oddHours) score += 30;

        return Math.min(score, 100);
    }

    public VisitorRiskLevel classify(int score) {
        if (score >= 80) return VisitorRiskLevel.CRITICAL;
        if (score >= 60) return VisitorRiskLevel.HIGH;
        if (score >= 30) return VisitorRiskLevel.MEDIUM;
        return VisitorRiskLevel.LOW;
    }
}
