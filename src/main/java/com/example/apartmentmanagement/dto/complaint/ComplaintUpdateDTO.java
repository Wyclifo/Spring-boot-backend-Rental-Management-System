package com.example.apartmentmanagement.dto.complaint;

import com.example.apartmentmanagement.model.Complaint;
import lombok.Data;

@Data
public class ComplaintUpdateDTO {
    private Complaint.ComplaintStatus status;

    private String resolutionNotes;
}
