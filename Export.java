package com.example;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import java.io.FileOutputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

public class Export {

    public static void exportCSV(String result) {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileFilter(
                new FileNameExtensionFilter("CSV-файлы", "csv"));

        chooser.setSelectedFile(new File("result.csv"));

        if (chooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getPath() + ".csv");
        }

        String csv = "Показатель;Значение\n";

        String[] lines = result.split("\\R");

        for (String line : lines) {

            if (line.contains(":")) {
                csv += line.replaceFirst(":\\s*", ";") + "\n";
            } else if (!line.isBlank()) {
                csv += line + ";\n";
            }
        }

        try {
            Files.writeString(file.toPath(), "\uFEFF" + csv);
        } catch (IOException e) {
            return;
        }
    }

    public static void exportXLSX(String result) {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileFilter(
                new FileNameExtensionFilter("Excel-файлы", "xlsx"));

        chooser.setSelectedFile(new File("result.xlsx"));

        if (chooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        if (!file.getName().endsWith(".xlsx")) {
            file = new File(file.getPath() + ".xlsx");
        }

        try (XSSFWorkbook workbook = new XSSFWorkbook();
            FileOutputStream output = new FileOutputStream(file)) {

            Sheet sheet = workbook.createSheet("Результаты");

            Row header = sheet.createRow(0);

            header.createCell(0).setCellValue("Показатель");
            header.createCell(1).setCellValue("Значение");

            String[] lines = result.split("\\R");

            int rowNumber = 1;

            for (String line : lines) {

                if (line.isBlank()) {
                    continue;
                }

                String[] data = line.split(":", 2);

                Row row = sheet.createRow(rowNumber);

                row.createCell(0).setCellValue(data[0]);

                if (data.length == 2) {
                    row.createCell(1).setCellValue(data[1].trim());
                }

                rowNumber++;
            }

            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);

            workbook.write(output);

        } catch (IOException e) {
            return;
        }
    }

    public static void exportPDF(String result) {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileFilter(
                new FileNameExtensionFilter("PDF-файлы", "pdf"));

        chooser.setSelectedFile(new File("result.pdf"));

        if (chooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        if (!file.getName().toLowerCase().endsWith(".pdf")) {
            file = new File(file.getPath() + ".pdf");
        }

        try (PDDocument document = new PDDocument()) {

            PDType0Font font = PDType0Font.load(document,
                    new File("C:/Windows/Fonts/arial.ttf"));

            String[] lines = result.split("\\R");

            int index = 0;

            while (index < lines.length) {

                PDPage page = new PDPage(PDRectangle.A4);

                document.addPage(page);

                try (PDPageContentStream content =
                        new PDPageContentStream(document, page)) {

                    content.beginText();

                    content.setFont(font, 12);
                    content.setLeading(18);
                    content.newLineAtOffset(40, 800);

                    content.showText("Результаты расчёта");
                    content.newLine();
                    content.newLine();

                    int lineCount = 0;

                    while (index < lines.length && lineCount < 40) {

                        content.showText(lines[index]);
                        content.newLine();

                        index++;
                        lineCount++;
                    }

                    content.endText();
                }
            }

            document.save(file);

        } catch (IOException e) {
            return;
        }
    }
}