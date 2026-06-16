package com.example.apartmentmanagement.service.receipts;

import com.example.apartmentmanagement.model.VisitorLog;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
@Service
public class VisitorPassPdfService {
    public byte[] generateVisitorPass(VisitorLog log) {

        try {

            ByteArrayOutputStream output = new ByteArrayOutputStream();

            Document document = new Document(PageSize.A4);

            PdfWriter.getInstance(document, output);

            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font bodyFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

            Paragraph title = new Paragraph("VISITOR PASS", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Visitor: " + log.getVisitor().getVisitorName(), bodyFont));
            document.add(new Paragraph("Phone: " + log.getVisitor().getPhone(), bodyFont));
            document.add(new Paragraph("National ID: " + log.getVisitor().getNationalId(), bodyFont));
            document.add(new Paragraph("Purpose: " + log.getVisitor().getPurpose(), bodyFont));
            document.add(new Paragraph("Tenant ID: " + log.getTenant().getId(), bodyFont));
            document.add(new Paragraph("Visitor Name: " + log.getVisitor().getVisitorName(), bodyFont));
            document.add(new Paragraph("Status: " + log.getStatus(), bodyFont));
            document.add(new Paragraph("Check-in: " + log.getCheckIn(), bodyFont));

            document.close();

            return output.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF", e);
        }
    }
}
