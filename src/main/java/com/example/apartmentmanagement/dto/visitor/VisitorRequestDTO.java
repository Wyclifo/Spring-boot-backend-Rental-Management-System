package com.example.apartmentmanagement.dto.visitor;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitorRequestDTO {
    private String visitorName;
    private String phone;
    private String nationalId;
    private String purpose;
}
