
package edu.iiitb.academic_erp.service;

import edu.iiitb.academic_erp.entity.EmployeeSalary;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Service
public class SalarySlipService {

    private static final Color NAVY = new Color(20, 43, 74);
    private static final Color BLUE = new Color(36, 91, 155);
    private static final Color LIGHT_BLUE = new Color(239, 245, 252);
    private static final Color LIGHT_GREY = new Color(245, 247, 250);
    private static final Color DARK = new Color(35, 49, 67);
    private static final Color MUTED = new Color(105, 120, 140);
    private static final Color GREEN = new Color(22, 132, 91);
    private static final Color BORDER = new Color(225, 232, 240);
    private static final Color WHITE = Color.WHITE;

    private static final PDType1Font BOLD =
            new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);

    private static final PDType1Font REGULAR =
            new PDType1Font(Standard14Fonts.FontName.HELVETICA);

    private static final PDType1Font ITALIC =
            new PDType1Font(Standard14Fonts.FontName.HELVETICA_OBLIQUE);

    public byte[] generate(EmployeeSalary salary) {

        try (
                PDDocument document = new PDDocument();
                ByteArrayOutputStream output = new ByteArrayOutputStream()
        ) {

            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float pageWidth = page.getMediaBox().getWidth();

            try (
                    PDPageContentStream content =
                            new PDPageContentStream(document, page)
            ) {

                // --------------------------------
                // 1. PROFESSIONAL HEADER
                // --------------------------------

                fillRect(
                        content,
                        0,
                        717,
                        pageWidth,
                        125,
                        NAVY
                );

                drawText(
                        content,
                        "ACADEMIC ERP",
                        48,
                        790,
                        23,
                        WHITE,
                        BOLD
                );

                drawText(
                        content,
                        "EMPLOYEE SALARY MANAGEMENT",
                        49,
                        771,
                        9,
                        new Color(205, 219, 237),
                        BOLD
                );

                drawText(
                        content,
                        "EMPLOYEE SALARY SLIP",
                        48,
                        735,
                        16,
                        WHITE,
                        BOLD
                );

                drawText(
                        content,
                        "CONFIDENTIAL DOCUMENT",
                        390,
                        735,
                        8,
                        new Color(205, 219, 237),
                        BOLD
                );

                // --------------------------------
                // 2. DOCUMENT INFORMATION
                // --------------------------------

                drawText(
                        content,
                        "SALARY STATEMENT",
                        48,
                        687,
                        10,
                        BLUE,
                        BOLD
                );

                drawText(
                        content,
                        "This document contains the employee's salary payment details.",
                        48,
                        670,
                        9,
                        MUTED,
                        REGULAR
                );

                // --------------------------------
                // 3. EMPLOYEE INFORMATION CARD
                // --------------------------------

                drawCard(
                        content,
                        48,
                        520,
                        499,
                        125,
                        WHITE
                );

                drawSectionTitle(
                        content,
                        "EMPLOYEE INFORMATION",
                        68,
                        620
                );

                EmployeeSalary record = salary;

                String employeeId =
                        safe(record.getEmployee().getEmployeeId());

                String employeeName =
                        safe(record.getEmployee().getFullName());

                String employeeEmail =
                        safe(record.getEmployee().getEmail());

                drawField(
                        content,
                        "EMPLOYEE ID",
                        employeeId,
                        68,
                        590
                );

                drawField(
                        content,
                        "EMPLOYEE NAME",
                        employeeName,
                        310,
                        590
                );

                drawField(
                        content,
                        "EMAIL ADDRESS",
                        employeeEmail,
                        68,
                        550
                );

                // --------------------------------
                // 4. PAYMENT INFORMATION CARD
                // --------------------------------

                drawCard(
                        content,
                        48,
                        350,
                        499,
                        145,
                        WHITE
                );

                drawSectionTitle(
                        content,
                        "PAYMENT INFORMATION",
                        68,
                        470
                );

                String paymentDate =
                        record.getPaymentDate().format(
                                DateTimeFormatter.ofPattern("dd MMMM yyyy")
                        );

                String salaryMonth =
                        record.getPaymentDate().format(
                                DateTimeFormatter.ofPattern("MMMM yyyy")
                        );

                drawField(
                        content,
                        "SALARY MONTH",
                        salaryMonth,
                        68,
                        438
                );

                drawField(
                        content,
                        "PAYMENT DATE",
                        paymentDate,
                        310,
                        438
                );

                drawText(
                        content,
                        "DESCRIPTION",
                        68,
                        400,
                        8,
                        MUTED,
                        BOLD
                );

                drawWrappedText(
                        content,
                        safe(record.getDescription()),
                        68,
                        382,
                        450,
                        9,
                        DARK,
                        REGULAR
                );

                // --------------------------------
                // 5. NET SALARY HIGHLIGHT
                // --------------------------------

                fillRoundedRect(
                        content,
                        48,
                        235,
                        499,
                        90,
                        LIGHT_BLUE
                );

                drawText(
                        content,
                        "NET SALARY PAID",
                        70,
                        293,
                        10,
                        BLUE,
                        BOLD
                );

                NumberFormat currencyFormat =
                        NumberFormat.getNumberInstance(
                                new Locale("en", "IN")
                        );

                currencyFormat.setMinimumFractionDigits(2);
                currencyFormat.setMaximumFractionDigits(2);

                String amount =
                        "INR " + currencyFormat.format(record.getAmount());

                drawText(
                        content,
                        amount,
                        70,
                        263,
                        25,
                        GREEN,
                        BOLD
                );

                // --------------------------------
                // 6. FOOTER
                // --------------------------------

                drawLine(
                        content,
                        48,
                        105,
                        547,
                        105,
                        BORDER
                );

                drawText(
                        content,
                        "Computer-generated salary statement.",
                        48,
                        85,
                        9,
                        MUTED,
                        ITALIC
                );

                drawText(
                        content,
                        "For any discrepancy, please contact the ERP administration.",
                        48,
                        69,
                        8,
                        MUTED,
                        REGULAR
                );

                drawText(
                        content,
                        "ACADEMIC ERP",
                        465,
                        85,
                        8,
                        NAVY,
                        BOLD
                );

                drawText(
                        content,
                        "CONFIDENTIAL",
                        465,
                        69,
                        7,
                        MUTED,
                        BOLD
                );
            }

            document.save(output);

            return output.toByteArray();

        } catch (IOException ex) {

            throw new IllegalStateException(
                    "Unable to generate salary slip.",
                    ex
            );
        }
    }

    // --------------------------------
    // HELPER METHODS
    // --------------------------------

    private void drawText(
            PDPageContentStream content,
            String text,
            float x,
            float y,
            float fontSize,
            Color color,
            PDType1Font font
    ) throws IOException {

        content.beginText();

        content.setFont(font, fontSize);
        content.setNonStrokingColor(color);

        content.newLineAtOffset(x, y);

        content.showText(safe(text));

        content.endText();
    }

    private void drawField(
            PDPageContentStream content,
            String label,
            String value,
            float x,
            float y
    ) throws IOException {

        drawText(
                content,
                label,
                x,
                y,
                8,
                MUTED,
                BOLD
        );

        drawText(
                content,
                value,
                x,
                y - 17,
                11,
                DARK,
                BOLD
        );
    }

    private void drawSectionTitle(
            PDPageContentStream content,
            String title,
            float x,
            float y
    ) throws IOException {

        drawText(
                content,
                title,
                x,
                y,
                10,
                NAVY,
                BOLD
        );
    }

    private void drawCard(
            PDPageContentStream content,
            float x,
            float y,
            float width,
            float height,
            Color background
    ) throws IOException {

        fillRoundedRect(
                content,
                x,
                y,
                width,
                height,
                background
        );

        content.setStrokingColor(BORDER);
        content.setLineWidth(0.7f);

        content.addRect(x, y, width, height);
        content.stroke();
    }

    private void fillRect(
            PDPageContentStream content,
            float x,
            float y,
            float width,
            float height,
            Color color
    ) throws IOException {

        content.setNonStrokingColor(color);
        content.addRect(x, y, width, height);
        content.fill();
    }

    private void fillRoundedRect(
            PDPageContentStream content,
            float x,
            float y,
            float width,
            float height,
            Color color
    ) throws IOException {

        float radius = 10;

        content.setNonStrokingColor(color);

        content.moveTo(x + radius, y);

        content.lineTo(x + width - radius, y);
        content.curveTo(
                x + width, y,
                x + width, y,
                x + width, y + radius
        );

        content.lineTo(x + width, y + height - radius);
        content.curveTo(
                x + width, y + height,
                x + width, y + height,
                x + width - radius, y + height
        );

        content.lineTo(x + radius, y + height);
        content.curveTo(
                x, y + height,
                x, y + height,
                x, y + height - radius
        );

        content.lineTo(x, y + radius);
        content.curveTo(
                x, y,
                x, y,
                x + radius, y
        );

        content.closePath();
        content.fill();
    }

    private void drawLine(
            PDPageContentStream content,
            float x1,
            float y1,
            float x2,
            float y2,
            Color color
    ) throws IOException {

        content.setStrokingColor(color);
        content.setLineWidth(0.8f);

        content.moveTo(x1, y1);
        content.lineTo(x2, y2);

        content.stroke();
    }

    private void drawWrappedText(
            PDPageContentStream content,
            String text,
            float x,
            float y,
            float maxWidth,
            float fontSize,
            Color color,
            PDType1Font font
    ) throws IOException {

        String[] words = safe(text).split("\\s+");

        StringBuilder line = new StringBuilder();

        float currentY = y;

        for (String word : words) {

            String candidate = line.length() == 0
                    ? word
                    : line + " " + word;

            float width =
                    font.getStringWidth(candidate) * fontSize / 1000;

            if (width > maxWidth && line.length() > 0) {

                drawText(
                        content,
                        line.toString(),
                        x,
                        currentY,
                        fontSize,
                        color,
                        font
                );

                currentY -= 14;
                line = new StringBuilder(word);

            } else {

                line = new StringBuilder(candidate);
            }
        }

        if (line.length() > 0) {

            drawText(
                    content,
                    line.toString(),
                    x,
                    currentY,
                    fontSize,
                    color,
                    font
            );
        }
    }

    private String safe(String value) {

        if (value == null || value.isBlank()) {
            return "Not available";
        }

        return value.replaceAll("[^\\x20-\\x7E]", " ");
    }
}
