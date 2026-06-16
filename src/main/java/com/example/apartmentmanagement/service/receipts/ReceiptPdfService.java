package com.example.apartmentmanagement.service.receipts;

import com.example.apartmentmanagement.model.Payment;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import org.springframework.stereotype.Service;
import com.lowagie.text.pdf.PdfWriter;


import java.io.ByteArrayOutputStream;

@Service
public class ReceiptPdfService {

    public byte[] generateReceipt(Payment payment) {

        try {

            ByteArrayOutputStream output = new ByteArrayOutputStream();

            Document document = new Document(PageSize.A4);

            PdfWriter.getInstance(document, output);

            document.open();

            Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font bodyFont = new Font(Font.HELVETICA, 12);

            Paragraph title = new Paragraph("PAYMENT RECEIPT", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Apartment Management System", bodyFont));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);

            addRow(table, "Receipt No", payment.getReference());
            addRow(table, "Invoice", payment.getInvoice().getInvoiceNumber());
            addRow(table, "Amount", payment.getAmount().toString());
            addRow(table, "Payment Method", payment.getPaymentMethod().name());
            addRow(table, "Phone", payment.getPhoneNumber());
            addRow(table, "Payment Date", payment.getCreatedAt().toString());

            document.add(table);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Thank you for your payment.", bodyFont));

            document.close();

            return output.toByteArray();

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    private void addRow(PdfPTable table, String key, String value) {

        table.addCell(new PdfPCell(new Phrase(key)));
        table.addCell(new PdfPCell(new Phrase(value)));
    }
}
