package com.example.apartmentmanagement.dto.ai;

import com.example.apartmentmanagement.enumnumbers.VisitorRiskLevel;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VisitorRiskAssessmentDTO {
    private Long visitorId;
    private int riskScore;
    private String reason;
    private VisitorRiskLevel riskLevel;
}
