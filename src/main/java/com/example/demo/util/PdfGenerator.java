package com.example.demo.util;

import com.example.demo.model.Resume;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;

public class PdfGenerator {

    public static void generateClassicResume(Resume resume, ByteArrayOutputStream baos) {
        Document document = new Document(PageSize.A4, 50, 50, 40, 40);
        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            Font headerFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font subHeaderFont = new Font(Font.HELVETICA, 14, Font.BOLD, Color.BLUE);
            Font normalFont = new Font(Font.HELVETICA, 12);

            // Name and Contact
            Paragraph name = new Paragraph(resume.getFullName(), headerFont);
            name.setAlignment(Element.ALIGN_CENTER);
            document.add(name);

            Paragraph contact = new Paragraph(
                    joinWithSeparator(resume.getEmail(), resume.getPhone(), resume.getLocation()), normalFont);
            contact.setAlignment(Element.ALIGN_CENTER);
            document.add(contact);

            Paragraph links = new Paragraph(
                    joinWithSeparator(resume.getLinkedin(), resume.getPortfolio()), normalFont);
            links.setAlignment(Element.ALIGN_CENTER);
            document.add(links);

            document.add(Chunk.NEWLINE);

            addSection(document, "Professional Summary", resume.getSummary(), subHeaderFont, normalFont);
            addSection(document, "Education", resume.getEducation(), subHeaderFont, normalFont);
            addSection(document, "Experience", resume.getExperience(), subHeaderFont, normalFont);
            addSection(document, "Projects", resume.getProjects(), subHeaderFont, normalFont);
            addSection(document, "Certifications", resume.getCertifications(), subHeaderFont, normalFont);
            addSection(document, "Awards", resume.getAwards(), subHeaderFont, normalFont);
            addSection(document, "Skills", resume.getSkills(), subHeaderFont, normalFont);
            addSection(document, "Languages", resume.getLanguages(), subHeaderFont, normalFont);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
    }

    public static void generateTwoColumnResume(Resume resume, ByteArrayOutputStream baos) {
        Document document = new Document(PageSize.A4, 36, 36, 36, 36);
        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            Font nameFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font sectionFont = new Font(Font.HELVETICA, 12, Font.BOLD, Color.BLUE);
            Font normalFont = new Font(Font.HELVETICA, 11);

            // === Outer Wrapper Table (1 column) ===
            PdfPTable wrapper = new PdfPTable(1);
            wrapper.setWidthPercentage(100);
            wrapper.getDefaultCell().setBorder(Rectangle.NO_BORDER);

            // === Header Section (Name + Contact + Links) ===
            PdfPCell headerCell = new PdfPCell();
            headerCell.setBorder(Rectangle.NO_BORDER);
            headerCell.setPaddingBottom(10);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);

            if (isNotEmpty(resume.getFullName())) {
                Paragraph name = new Paragraph(resume.getFullName(), nameFont);
                name.setAlignment(Element.ALIGN_CENTER);
                headerCell.addElement(name);
            }

            String contact = joinWithSeparator(resume.getEmail(), resume.getPhone(), resume.getLocation());
            if (isNotEmpty(contact)) {
                Paragraph contactPara = new Paragraph(contact, normalFont);
                contactPara.setAlignment(Element.ALIGN_CENTER);
                headerCell.addElement(contactPara);
            }

            String links = joinWithSeparator(resume.getLinkedin(), resume.getPortfolio());
            if (isNotEmpty(links)) {
                Paragraph linksPara = new Paragraph(links, normalFont);
                linksPara.setAlignment(Element.ALIGN_CENTER);
                headerCell.addElement(linksPara);
            }

            wrapper.addCell(headerCell);

            // === Two-Column Layout ===
            PdfPTable twoColumn = new PdfPTable(2);
            twoColumn.setWidthPercentage(100);
            twoColumn.setWidths(new float[]{1f, 1f});

            PdfPCell leftCell = new PdfPCell();
            leftCell.setBorder(Rectangle.NO_BORDER);
            leftCell.setPaddingRight(10f);

            PdfPCell rightCell = new PdfPCell();
            rightCell.setBorder(Rectangle.NO_BORDER);
            rightCell.setPaddingLeft(10f);

            // Left Column: Summary, Skills, Education, Languages, Certifications, Awards
            addSubSection(leftCell, "Professional Summary", resume.getSummary(), sectionFont, normalFont);
            addSubSection(leftCell, "Skills", resume.getSkills(), sectionFont, normalFont);
            addSubSection(leftCell, "Education", resume.getEducation(), sectionFont, normalFont);
            addSubSection(leftCell, "Languages", resume.getLanguages(), sectionFont, normalFont);
            addSubSection(leftCell, "Certifications", resume.getCertifications(), sectionFont, normalFont);

            // Right Column: Experience, Projects, Awards
            addSubSection(rightCell, "Experience", resume.getExperience(), sectionFont, normalFont);
            addSubSection(rightCell, "Projects", resume.getProjects(), sectionFont, normalFont);
            addSubSection(rightCell, "Awards", resume.getAwards(), sectionFont, normalFont);
            twoColumn.addCell(leftCell);
            twoColumn.addCell(rightCell);

            PdfPCell contentCell = new PdfPCell(twoColumn);
            contentCell.setBorder(Rectangle.NO_BORDER);
            wrapper.addCell(contentCell);

            // Add the wrapper table to the document
            document.add(wrapper);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
    }
    public static void generateTwoColumnColoredResume(Resume resume, ByteArrayOutputStream baos) {
        Document document = new Document(PageSize.A4, 36, 36, 36, 36);
        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            // Define colors and fonts
            Color leftBgColor = new Color(230, 236, 245); // Light blue-gray background
            Font nameFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font sectionFont = new Font(Font.HELVETICA, 12, Font.BOLD, Color.BLUE);
            Font normalFont = new Font(Font.HELVETICA, 11);

            // === Outer Wrapper Table (1 column) ===
            PdfPTable wrapper = new PdfPTable(1);
            wrapper.setWidthPercentage(100);
            wrapper.getDefaultCell().setBorder(Rectangle.NO_BORDER);

            // === Header Section (Name + Contact + Links) ===
            PdfPCell headerCell = new PdfPCell();
            headerCell.setBorder(Rectangle.NO_BORDER);
            headerCell.setPaddingBottom(10);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);

            if (isNotEmpty(resume.getFullName())) {
                Paragraph name = new Paragraph(resume.getFullName(), nameFont);
                name.setAlignment(Element.ALIGN_CENTER);
                headerCell.addElement(name);
            }

            String contact = joinWithSeparator(resume.getEmail(), resume.getPhone(), resume.getLocation());
            if (isNotEmpty(contact)) {
                Paragraph contactPara = new Paragraph(contact, normalFont);
                contactPara.setAlignment(Element.ALIGN_CENTER);
                headerCell.addElement(contactPara);
            }

            String links = joinWithSeparator(resume.getLinkedin(), resume.getPortfolio());
            if (isNotEmpty(links)) {
                Paragraph linksPara = new Paragraph(links, normalFont);
                linksPara.setAlignment(Element.ALIGN_CENTER);
                headerCell.addElement(linksPara);
            }

            wrapper.addCell(headerCell);

            // === Two-Column Layout ===
            PdfPTable twoColumn = new PdfPTable(2);
            twoColumn.setWidthPercentage(100);
            twoColumn.setWidths(new float[]{1f, 1.5f}); // Slightly wider right side

            // Left Column
            PdfPCell leftCell = new PdfPCell();
            leftCell.setBorder(Rectangle.NO_BORDER);
            leftCell.setPadding(10f);
            leftCell.setBackgroundColor(leftBgColor);

            // Right Column
            PdfPCell rightCell = new PdfPCell();
            rightCell.setBorder(Rectangle.NO_BORDER);
            rightCell.setPaddingLeft(10f);
            rightCell.setPaddingRight(5f);

            // Left Column Content
            addSubSection(leftCell, "Professional Summary", resume.getSummary(), sectionFont, normalFont);
            addSubSection(leftCell, "Skills", resume.getSkills(), sectionFont, normalFont);
            addSubSection(leftCell, "Education", resume.getEducation(), sectionFont, normalFont);
            addSubSection(leftCell, "Languages", resume.getLanguages(), sectionFont, normalFont);
            addSubSection(leftCell, "Certifications", resume.getCertifications(), sectionFont, normalFont);

            // Right Column Content
            addSubSection(rightCell, "Experience", resume.getExperience(), sectionFont, normalFont);
            addSubSection(rightCell, "Projects", resume.getProjects(), sectionFont, normalFont);
            addSubSection(rightCell, "Awards", resume.getAwards(), sectionFont, normalFont);

            twoColumn.addCell(leftCell);
            twoColumn.addCell(rightCell);

            // Add two-column layout to wrapper
            PdfPCell contentCell = new PdfPCell(twoColumn);
            contentCell.setBorder(Rectangle.NO_BORDER);
            wrapper.addCell(contentCell);

            // Add everything to document
            document.add(wrapper);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
    }

    public static void generateSantiagoResume(Resume resume, ByteArrayOutputStream baos) {
        Document document = new Document(PageSize.A4, 36, 36, 36, 36);
        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            // Main colors and fonts
            Color headingTextColor = new Color(45, 62, 80);         // Dark slate blue (text)
            Color headingBackground = new Color(230, 236, 245);     // Light gray-blue (background)

            Font nameFont = new Font(Font.HELVETICA, 22, Font.BOLD, headingTextColor);
            Font sectionFont = new Font(Font.HELVETICA, 12, Font.BOLD);
            Font textFont = new Font(Font.HELVETICA, 10);

            // === Name ===
            if (isNotEmpty(resume.getFullName())) {
                Paragraph name = new Paragraph(resume.getFullName().toUpperCase(), nameFont);
                name.setSpacingAfter(8);
                name.setAlignment(Element.ALIGN_CENTER);
                document.add(name);
            }

            // === Contact Info ===
            String contactLine = joinWithSeparator(resume.getEmail(), resume.getPhone(), resume.getLocation());
            if (isNotEmpty(contactLine)) {
                Paragraph contact = new Paragraph(contactLine, textFont);
                contact.setSpacingAfter(4);
                contact.setAlignment(Element.ALIGN_CENTER);
                document.add(contact);
            }

            String links = joinWithSeparator(resume.getLinkedin(), resume.getPortfolio());
            if (isNotEmpty(links)) {
                Paragraph linksPara = new Paragraph(links, textFont);
                linksPara.setSpacingAfter(15);
                linksPara.setAlignment(Element.ALIGN_CENTER);
                document.add(linksPara);
            }

            // === Resume Sections ===
            addSantiagoSectionWithBar(document, "Profile", resume.getSummary(), sectionFont, textFont, headingBackground);
            addSantiagoSectionWithBar(document, "Work Experience", resume.getExperience(), sectionFont, textFont, headingBackground);
            addSantiagoSectionWithBar(document, "Projects", resume.getProjects(), sectionFont, textFont, headingBackground);
            addSantiagoSectionWithBar(document, "Education", resume.getEducation(), sectionFont, textFont, headingBackground);
            addSantiagoSectionWithBar(document, "Skills", resume.getSkills(), sectionFont, textFont, headingBackground);
            addSantiagoSectionWithBar(document, "Certifications", resume.getCertifications(), sectionFont, textFont, headingBackground);
            addSantiagoSectionWithBar(document, "Awards", resume.getAwards(), sectionFont, textFont, headingBackground);
            addSantiagoSectionWithBar(document, "Languages", resume.getLanguages(), sectionFont, textFont, headingBackground);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
    }

    // ---------------------------------------------
    // New Method: Colored Resume Template
    // ---------------------------------------------

    
    public static void generateColoredResume(Resume resume, ByteArrayOutputStream baos) {
        Document document = new Document(PageSize.A4, 40, 40, 40, 40);
        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            Color primaryBlue = new Color(0, 102, 204);
            Color headerBackground = new Color(230, 236, 245);
            Color textColor = Color.DARK_GRAY;

            Font nameFont = new Font(Font.HELVETICA, 24, Font.BOLD, primaryBlue);
            Font contactFont = new Font(Font.HELVETICA, 11, Font.NORMAL, textColor);
            Font sectionTitleFont = new Font(Font.HELVETICA, 14, Font.BOLD, primaryBlue);
            Font contentFont = new Font(Font.HELVETICA, 11, Font.NORMAL, textColor);

            // --- Header ---
            if (isNotEmpty(resume.getFullName())) {
                Paragraph name = new Paragraph(resume.getFullName().toUpperCase(), nameFont);
                name.setAlignment(Element.ALIGN_CENTER);
                document.add(name);
            }

            String contactLine = joinWithSeparator(resume.getEmail(), resume.getPhone(), resume.getLocation());
            if (isNotEmpty(contactLine)) {
                Paragraph contactPara = new Paragraph("\u2709 " + contactLine, contactFont); // ✉
                contactPara.setAlignment(Element.ALIGN_CENTER);
                document.add(contactPara);
            }

            String links = joinWithSeparator(resume.getLinkedin(), resume.getPortfolio());
            if (isNotEmpty(links)) {
                Paragraph linksPara = new Paragraph("\uD83D\uDD17 " + links, contactFont); // 🔗
                linksPara.setAlignment(Element.ALIGN_CENTER);
                document.add(linksPara);
            }

            document.add(Chunk.NEWLINE);

            // --- Resume Sections ---
            addColoredSection(document, "\uD83D\uDCC4 Professional Summary", resume.getSummary(), sectionTitleFont, contentFont, headerBackground); // 📄
            addColoredSection(document, "\uD83C\uDF93 Education", resume.getEducation(), sectionTitleFont, contentFont, headerBackground); // 🎓
            addColoredSection(document, "\uD83D\uDCBC Experience", resume.getExperience(), sectionTitleFont, contentFont, headerBackground); // 💼
            addColoredSection(document, "\uD83D\uDCDD Projects", resume.getProjects(), sectionTitleFont, contentFont, headerBackground); // 📝
            addColoredSection(document, "\uD83C\uDFC6 Certifications", resume.getCertifications(), sectionTitleFont, contentFont, headerBackground); // 🏆
            addColoredSection(document, "\u2728 Awards", resume.getAwards(), sectionTitleFont, contentFont, headerBackground); // ✨
            addSkillSectionWithDots(document, "\uD83D\uDD27 Skills", resume.getSkills(), sectionTitleFont, contentFont, headerBackground); // 🔧
            addSkillSectionWithDots(document, "\uD83C\uDF10 Languages", resume.getLanguages(), sectionTitleFont, contentFont, headerBackground); // 🌐

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
    }
    private static void addColoredSection(Document document, String sectionTitle, String content,
            Font sectionTitleFont, Font contentFont, Color bgColor) throws DocumentException {
if (isNotEmpty(content)) {
PdfPTable sectionTable = new PdfPTable(1);
sectionTable.setWidthPercentage(100);

PdfPCell titleCell = new PdfPCell(new Phrase(sectionTitle, sectionTitleFont));
titleCell.setBackgroundColor(bgColor);
titleCell.setBorder(Rectangle.NO_BORDER);
titleCell.setPadding(5f);
titleCell.setHorizontalAlignment(Element.ALIGN_LEFT);
sectionTable.addCell(titleCell);
document.add(sectionTable);

document.add(Chunk.NEWLINE);

Paragraph paragraph = new Paragraph(content, contentFont);
paragraph.setSpacingAfter(10);
document.add(paragraph);
}
}

    private static void addSkillSectionWithDots(Document document, String sectionTitle, String content,
            Font sectionTitleFont, Font contentFont, Color bgColor) throws DocumentException {
if (isNotEmpty(content)) {
PdfPTable sectionTable = new PdfPTable(1);
sectionTable.setWidthPercentage(100);

PdfPCell titleCell = new PdfPCell(new Phrase(sectionTitle, sectionTitleFont));
titleCell.setBackgroundColor(bgColor);
titleCell.setBorder(Rectangle.NO_BORDER);
titleCell.setPadding(5f);
sectionTable.addCell(titleCell);
document.add(sectionTable);

document.add(Chunk.NEWLINE);

com.lowagie.text.List bulletList = new com.lowagie.text.List(com.lowagie.text.List.UNORDERED);
bulletList.setListSymbol("\u2022 "); // • Bullet point
for (String item : content.split(",")) {
if (isNotEmpty(item)) {
bulletList.add(new ListItem(item.trim(), contentFont));
}
}
document.add(bulletList);
document.add(Chunk.NEWLINE);
}
}


    // ---------------------------------------------
    // Common Helper Methods
    // ---------------------------------------------
    private static void addSection(Document doc, String title, String content, Font titleFont, Font contentFont) throws DocumentException {
        if (isNotEmpty(content)) {
            doc.add(new Paragraph(title, titleFont));
            doc.add(new Paragraph(content, contentFont));
            doc.add(Chunk.NEWLINE);
        }
    }

    private static void addSubSection(PdfPCell cell, String title, String content, Font titleFont, Font contentFont) {
        if (isNotEmpty(content)) {
            cell.addElement(new Paragraph(title, titleFont));
            cell.addElement(new Paragraph(content, contentFont));
            cell.addElement(Chunk.NEWLINE);
        }
    }

    private static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    private static String joinWithSeparator(String... items) {
        StringBuilder sb = new StringBuilder();
        for (String item : items) {
            if (isNotEmpty(item)) {
                if (sb.length() > 0) {
                    sb.append(" | ");
                }
                sb.append(item.trim());
            }
        }
        return sb.toString();
    }

    private static void addSantiagoSectionWithBar(Document doc, String title, String content, Font baseTitleFont, Font contentFont, Color bgColor) throws DocumentException {
        if (isNotEmpty(content)) {
            Font titleFont = new Font(baseTitleFont);
            titleFont.setColor(new Color(45, 62, 80));

            PdfPTable headingTable = new PdfPTable(1);
            headingTable.setWidthPercentage(100);
            PdfPCell headingCell = new PdfPCell(new Phrase(title.toUpperCase(), titleFont));
            headingCell.setBackgroundColor(bgColor);
            headingCell.setBorder(Rectangle.NO_BORDER);
            headingCell.setPaddingTop(6f);
            headingCell.setPaddingBottom(6f);
            headingCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headingCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
            headingTable.addCell(headingCell);
            doc.add(headingTable);

            doc.add(Chunk.NEWLINE);

            Paragraph sectionBody = new Paragraph(content, contentFont);
            sectionBody.setAlignment(Element.ALIGN_LEFT);
            sectionBody.setSpacingAfter(10);
            doc.add(sectionBody);
        }
    }
}
