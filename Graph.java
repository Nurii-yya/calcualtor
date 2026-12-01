package com.example;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

public class Graph {

    public static void showMoldGraph(ArrayList<Moldcalculator> history) {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (int i = 0; i < history.size(); i++) {
            dataset.addValue(history.get(i).getWaterConsumption(),
                    "Расход воды", String.valueOf(i + 1));
        }

        showGraph(dataset, "Расход воды в кристаллизаторе");
    }

    public static void showCoolingGraph(ArrayList<CoolingCalculator> history) {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (int i = 0; i < history.size(); i++) {
            dataset.addValue(history.get(i).getWaterConsumption(),
                    "Расход воды", String.valueOf(i + 1));
        }

        showGraph(dataset, "Расход воды при вторичном охлаждении");
    }

    private static void showGraph(DefaultCategoryDataset dataset, String title) {

        JFreeChart chart = ChartFactory.createBarChart(
                title,
                "Номер набора",
                "Расход воды (м³/ч)",
                dataset);

        ChartPanel panel = new ChartPanel(chart);

        chart.getCategoryPlot().getRenderer().setSeriesPaint(
                0, new Color(245, 150, 170));

        JFrame frame = new JFrame(title);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JButton saveButton = new JButton("Сохранить в PDF");
        saveButton.setBackground(new Color(245, 150, 170));
        saveButton.addActionListener(e -> savePDF(chart));
        mainPanel.add(panel, BorderLayout.CENTER);
        mainPanel.add(saveButton, BorderLayout.SOUTH);
        frame.setContentPane(mainPanel);
        frame.setVisible(true);
    }

    private static void savePDF(JFreeChart chart) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("graph.pdf"));

        if (chooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        if (!file.getName().toLowerCase().endsWith(".pdf")) {
            file = new File(file.getPath() + ".pdf");
        }

        try (PDDocument document = new PDDocument()) {

            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            PDImageXObject image = LosslessFactory.createFromImage(
                    document, chart.createBufferedImage(1000, 800));

            try (PDPageContentStream content =
                    new PDPageContentStream(document, page)) {

                content.drawImage(image, 40, 350, 515, 412);
            }

            document.save(file);

        } catch (IOException e) {
            return;
        }
    }
}
