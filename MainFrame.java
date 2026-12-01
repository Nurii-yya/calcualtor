package com.example;
import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.util.Locale;
import java.util.ArrayList;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import javax.swing.filechooser.FileNameExtensionFilter;

public class MainFrame extends JFrame{
    private ArrayList<Moldcalculator> moldHistory = new ArrayList<>();
    private ArrayList<CoolingCalculator> coolingHistory = new ArrayList<>();

    private JButton randomButton;
    private JButton randomCollingButton;
    private JButton loadButton;
    private JButton loadCollingButton;
    private Random random = new Random();
    private JTextField moldCountField;
    private JTextField collingCountField;

    private JComboBox<String> machineTypeBox;
    private JTextField widthField;
    private JTextField thicknessField;
    private JTextField speedField;
    private JTextField diameterField;
    private JTextField wallField;
    private JTextField lengthField;

    private JCheckBox limitWaterSpeedCheck;
    private JButton calculateButton;

    private JTextField carbonField;
    private JTextField manganeseField;
    private JTextField siliconField;
    private JTextField phosphorusField;
    private JTextField sulfurField;
    private JTextField nickelField;
    private JTextField liquidCoreLEngthField;
    private JTextField strandCountField;

    private JButton collingCalculateButton;

    public MainFrame() {
        setTitle("Калькулятор металлурга");
        setSize(850, 810);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        Color bgColor = new Color(239, 214, 221);
        Color fileColor = new Color(245, 239, 242);
        Color comboColor = new Color(171, 188, 204);
        Color buttonColor = new Color(245, 150, 170);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 16));
        setContentPane(tabbedPane);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgColor);
        mainPanel.setLayout(null);

        JPanel collingPanel = new JPanel();
        collingPanel.setBackground(bgColor);
        collingPanel.setLayout(null);

        tabbedPane.addTab("Кристаллизатор", mainPanel);
        tabbedPane.addTab("Вторичное охлаждение", collingPanel);

        Font labelFont = new Font("Arial", Font.BOLD, 18);
        Font fieldFont = new Font("Arial", Font.PLAIN, 18);
        Font buttonFont = new Font("Arial", Font.BOLD, 18);

        JLabel titleLabel = new JLabel("Тепловой расчет кристаллизатора");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(0, 15, 830, 35);
        mainPanel.add(titleLabel);

        JLabel typeLabel = new JLabel("Тип МНЛЗ: ");
        typeLabel.setFont(labelFont);
        typeLabel.setBounds(30, 70, 250, 35);
        mainPanel.add(typeLabel);

        JLabel widthLabel = new JLabel("Ширина заготовки (м): ");
        widthLabel.setFont(labelFont);
        widthLabel.setBounds(30, 125, 300, 35);
        mainPanel.add(widthLabel);

        JLabel thicknessLabel = new JLabel("Толщина заготовки (м): ");
        thicknessLabel.setFont(labelFont);
        thicknessLabel.setBounds(30, 180, 310, 35);
        mainPanel.add(thicknessLabel);

        JLabel speedLabel = new JLabel("Скорость разливки (м/мин): ");
        speedLabel.setFont(labelFont);
        speedLabel.setBounds(30, 235, 280, 35);
        mainPanel.add(speedLabel);

        JLabel diameterLabel = new JLabel("Диаметр канала (м): ");
        diameterLabel.setFont(labelFont);
        diameterLabel.setBounds(30, 290, 280, 35);
        mainPanel.add(diameterLabel);

        JLabel wallLabel = new JLabel("Толщина стенки (м): ");
        wallLabel.setFont(labelFont);
        wallLabel.setBounds(30, 345, 280, 35);
        mainPanel.add(wallLabel);

        JLabel lengthLabel = new JLabel("Высота кристаллизатора (м): ");
        lengthLabel.setFont(labelFont);
        lengthLabel.setBounds(30, 400, 320, 35);
        mainPanel.add(lengthLabel);

        machineTypeBox = new JComboBox<>(new String[] {
            "Криволинейная, гладкостенный", "Вертикальная, гладкостенный", "Вертикальная, профилированный"
        });

        machineTypeBox.setFont(fieldFont);
        machineTypeBox.setBackground(comboColor);
        machineTypeBox.setBounds(360, 70, 440, 42);
        mainPanel.add(machineTypeBox);

        widthField = new JTextField("1.3");
        widthField.setFont(fieldFont);
        widthField.setBackground(fileColor);
        widthField.setBounds(360, 125, 440, 42);
        mainPanel.add(widthField);

        thicknessField = new JTextField("0.16");
        thicknessField.setFont(fieldFont);
        thicknessField.setBackground(fileColor);
        thicknessField.setBounds(360, 180, 440, 42);
        mainPanel.add(thicknessField);

        speedField = new JTextField("1.3");
        speedField.setFont(fieldFont);
        speedField.setBackground(fileColor);
        speedField.setBounds(360, 235, 440, 42);
        mainPanel.add(speedField);

        diameterField = new JTextField("0.02");
        diameterField.setFont(fieldFont);
        diameterField.setBackground(fileColor);
        diameterField.setBounds(360, 290, 440, 42);
        mainPanel.add(diameterField);

        wallField = new JTextField("0.01");
        wallField.setFont(fieldFont);
        wallField.setBackground(fileColor);
        wallField.setBounds(360, 345, 440, 42);
        mainPanel.add(wallField);

        lengthField = new JTextField("1.0");
        lengthField.setFont(fieldFont);
        lengthField.setBackground(fileColor);
        lengthField.setBounds(360, 400, 440, 42);
        mainPanel.add(lengthField);

        limitWaterSpeedCheck = new JCheckBox( "Учитывать ограничение скорости воды");
        limitWaterSpeedCheck.setFont(new Font("Arial", Font.BOLD, 18));
        limitWaterSpeedCheck.setBackground(bgColor);
        limitWaterSpeedCheck.setBounds(30, 455, 500, 30);
        limitWaterSpeedCheck.setSelected(true);
        mainPanel.add(limitWaterSpeedCheck);

        JLabel moldCountLabel = new JLabel("Количество наборов");
        moldCountLabel.setFont(labelFont);
        moldCountLabel.setBounds(30, 500, 320, 35);
        mainPanel.add(moldCountLabel);

        moldCountField = new JTextField("1");
        moldCountField.setFont(fieldFont);
        moldCountField.setBackground(fileColor);
        moldCountField.setBounds(360, 500, 440, 35);
        mainPanel.add(moldCountField);

        calculateButton = new JButton("Рассчитать");
        calculateButton.setFont(buttonFont);
        calculateButton.setBackground(buttonColor);
        calculateButton.setFocusPainted(false);
        calculateButton.setBounds(560, 555, 180, 35);
        mainPanel.add(calculateButton);
        calculateButton.addActionListener(e -> {
            String result = calculate();
            if (result != null) {
                showResult(result);
            }
        });

        randomButton = new JButton("Случайные значения");
        randomButton.setFont(buttonFont);
        randomButton.setBackground(buttonColor);
        randomButton.setFocusPainted(false);
        randomButton.setBounds(280, 555, 260, 35);
        mainPanel.add(randomButton);
        randomButton.addActionListener(e -> generateRandom());
        randomButton.addActionListener(e -> generateMoldGroup());

        loadButton = new JButton("Загрузить из файла");
        loadButton.setFont(buttonFont);
        loadButton.setBackground(buttonColor);
        loadButton.setFocusPainted(false);
        loadButton.setBounds(30, 555, 230, 35);
        mainPanel.add(loadButton);

        loadButton.addActionListener(e -> loadMold());

        JLabel collingTitleLabel = new JLabel("Тепловой расчет вторичного охлаждения");
        collingTitleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        collingTitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        collingTitleLabel.setBounds(0, 15, 830, 35);
        collingPanel.add(collingTitleLabel);

        JLabel compositionLabel = new JLabel("Химический состав стали: ");
        compositionLabel.setFont(new Font("Arial", Font.BOLD, 20));
        compositionLabel.setBounds(30, 65, 500, 35);
        collingPanel.add(compositionLabel);

        JLabel carbonLabel = new JLabel("Содержание углерода (%): ");
        carbonLabel.setFont(labelFont);
        carbonLabel.setBounds(30, 110, 320, 35);
        collingPanel.add(carbonLabel);

        JLabel manganeseLabel = new JLabel("Содержание марганца (%): ");
        manganeseLabel.setFont(labelFont);
        manganeseLabel.setBounds(30, 155, 320, 35);
        collingPanel.add(manganeseLabel);

        JLabel siliconLabel = new JLabel("Содержание кремния (%): ");
        siliconLabel.setFont(labelFont);
        siliconLabel.setBounds(30, 200, 320, 35);
        collingPanel.add(siliconLabel);

        JLabel phosphorusLabel = new JLabel("Содержание фосфора (%): ");
        phosphorusLabel.setFont(labelFont);
        phosphorusLabel.setBounds(30, 245, 320, 35);
        collingPanel.add(phosphorusLabel);

        JLabel sulfurLabel = new JLabel("Содержание серы (%): ");
        sulfurLabel.setFont(labelFont);
        sulfurLabel.setBounds(30, 290, 320, 35);
        collingPanel.add(sulfurLabel);

        JLabel nickelLabel = new JLabel("Содержание никеля (%): ");
        nickelLabel.setFont(labelFont);
        nickelLabel.setBounds(30, 335, 320, 35);
        collingPanel.add(nickelLabel);

        carbonField = new JTextField("0.15");
        carbonField.setFont(fieldFont);
        carbonField.setBackground(fileColor);
        carbonField.setBounds(360, 110, 440, 35);
        collingPanel.add(carbonField);

        manganeseField = new JTextField("0.5");
        manganeseField.setFont(fieldFont);
        manganeseField.setBackground(fileColor);
        manganeseField.setBounds(360, 155, 440, 35);
        collingPanel.add(manganeseField);

        siliconField = new JTextField("0.2");
        siliconField.setFont(fieldFont);
        siliconField.setBackground(fileColor);
        siliconField.setBounds(360, 200, 440, 35);
        collingPanel.add(siliconField);

        phosphorusField = new JTextField("0.02");
        phosphorusField.setFont(fieldFont);
        phosphorusField.setBackground(fileColor);
        phosphorusField.setBounds(360, 245, 440, 35);
        collingPanel.add(phosphorusField);

        sulfurField = new JTextField("0.03");
        sulfurField.setFont(fieldFont);
        sulfurField.setBackground(fileColor);
        sulfurField.setBounds(360, 290, 440, 35);
        collingPanel.add(sulfurField);

        nickelField = new JTextField("0.0");
        nickelField.setFont(fieldFont);
        nickelField.setBackground(fileColor);
        nickelField.setBounds(360, 335, 440, 35);
        collingPanel.add(nickelField);

        JLabel collingParametersLabel = new JLabel("Параметры охлаждения");
        collingParametersLabel.setFont(new Font("Arial", Font.BOLD, 20));
        collingParametersLabel.setBounds(30, 385, 500, 35);
        collingPanel.add(collingParametersLabel);

        JLabel liquidCoreLengthLabel = new JLabel("Длина жидкой сердцевины (м)");
        liquidCoreLengthLabel.setFont(labelFont);
        liquidCoreLengthLabel.setBounds(30, 430, 330, 35);
        collingPanel.add(liquidCoreLengthLabel);

        JLabel strandCountLabel = new JLabel("Количество ручьев: ");
        strandCountLabel.setFont(labelFont);
        strandCountLabel.setBounds(30, 475, 320, 35);
        collingPanel.add(strandCountLabel);

        liquidCoreLEngthField = new JTextField("13.2");
        liquidCoreLEngthField.setFont(fieldFont);
        liquidCoreLEngthField.setBackground(fileColor);
        liquidCoreLEngthField.setBounds(360, 430, 440, 35);
        collingPanel.add(liquidCoreLEngthField);

        strandCountField = new JTextField("2");
        strandCountField.setFont(fieldFont);
        strandCountField.setBackground(fileColor);
        strandCountField.setBounds(360, 475, 440, 35);
        collingPanel.add(strandCountField);

        JLabel noteLabel = new JLabel("Параметры кристаллизатора берутся из первой вкладки.");
        noteLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        noteLabel.setBounds(30, 520, 770, 30);
        collingPanel.add(noteLabel);

        JLabel collingCountLabel = new JLabel("Количество наборов");
        collingCountLabel.setFont(labelFont);
        collingCountLabel.setBounds(30, 560, 320, 35);
        collingPanel.add(collingCountLabel);

        collingCountField = new JTextField("1");
        collingCountField.setFont(fieldFont);
        collingCountField.setBackground(fileColor);
        collingCountField.setBounds(360, 560, 440, 35);
        collingPanel.add(collingCountField);

        collingCalculateButton = new JButton("Рассчитать");
        collingCalculateButton.setFont(buttonFont);
        collingCalculateButton.setBackground(buttonColor);
        collingCalculateButton.setFocusPainted(false);
        collingCalculateButton.setBounds(560, 615, 180, 35);
        collingPanel.add(collingCalculateButton);

        collingCalculateButton.addActionListener(e -> {
            String result = calculateColling();
            if (result != null) {
                showResult(result);
            }
        });

        randomCollingButton = new JButton("Случайные значения");
        randomCollingButton.setFont(buttonFont);
        randomCollingButton.setBackground(buttonColor);
        randomCollingButton.setFocusPainted(false);
        randomCollingButton.setBounds(280, 615, 260, 35);
        collingPanel.add(randomCollingButton);
        randomCollingButton.addActionListener(e -> generateRandomColling());
        randomCollingButton.addActionListener(e -> generateCollingGroup());

        loadCollingButton = new JButton("Загрузить из файла");
        loadCollingButton.setFont(buttonFont);
        loadCollingButton.setBackground(buttonColor);
        loadCollingButton.setFocusPainted(false);
        loadCollingButton.setBounds(30, 615, 230, 35);
        collingPanel.add(loadCollingButton);
        loadCollingButton.addActionListener(e -> loadColling());

        JButton moldGraphButton = new JButton("Построить график");
        moldGraphButton.setFont(buttonFont);
        moldGraphButton.setBackground(buttonColor);
        moldGraphButton.setFocusPainted(false);
        moldGraphButton.setBounds(280, 605, 260, 35);
        mainPanel.add(moldGraphButton);
        moldGraphButton.addActionListener(e -> Graph.showMoldGraph(moldHistory));

        JButton coolingGraphButton = new JButton("Построить график");
        coolingGraphButton.setFont(buttonFont);
        coolingGraphButton.setBackground(buttonColor);
        coolingGraphButton.setFocusPainted(false);
        coolingGraphButton.setBounds(280, 665, 260, 35);
        collingPanel.add(coolingGraphButton);
        coolingGraphButton.addActionListener(e -> Graph.showCoolingGraph(coolingHistory));
    }

    private boolean isNumber(String text) {
        return text.matches("[0-9]+(\\.[0-9]+)?");
    }

    private int getCount(JTextField countField) {

        if (!countField.getText().matches("[0-9]{1,3}")) {
            JOptionPane.showMessageDialog(this,
                    "Введите целое число от 1 до 100!");
            return 0;
        }

        int count = Integer.parseInt(countField.getText());

        if (count < 1 || count > 100) {
            JOptionPane.showMessageDialog(this,
                    "Количество наборов должно быть от 1 до 100!");
            return 0;
        }

        return count;
    }

    private String calculate() {
        if (!isNumber(widthField.getText()) || !isNumber(thicknessField.getText()) || !isNumber(speedField.getText()) || !isNumber(diameterField.getText()) || !isNumber(wallField.getText()) || !isNumber(lengthField.getText())) {
            JOptionPane.showMessageDialog(this, "Введите корректные числовые значения!", "Ошибка ввода", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        double width = Double.parseDouble(widthField.getText());
        double thickness = Double.parseDouble(thicknessField.getText());
        double speed = Double.parseDouble(speedField.getText());
        double diameter = Double.parseDouble(diameterField.getText());
        double wall = Double.parseDouble(wallField.getText());
        double length = Double.parseDouble(lengthField.getText());

        Moldcalculator mold = new Moldcalculator(width, thickness, speed, diameter, wall, length);
        mold.setMachineType(machineTypeBox.getSelectedIndex());
        mold.setLimitWaterSpeed(limitWaterSpeedCheck.isSelected());

        String result = String.format(
            "Периметр: %.2f м%n%n"
            + "Расстояние между каналами: %.2f мм%n%n"
            + "Количество каналов: %d%n%n"
            + "Площадь сечения каналов: %.5f м²%n%n"
            + "Активная высота: %.2f м%n%n"
            + "Площадь теплообмена: %.3f м²%n%n"
            + "Плотность теплового потока: %.2f кВт/м²%n%n"
            + "Расчётная скорость воды: %.2f м/с%n%n"
            + "Принятая скорость воды: %.2f м/с%n%n"
            + "Расход охлаждающей воды: %.2f м³/ч",

            mold.getPerimeter(),
            mold.getChannelDistance() * 1000,
            mold.getCountChannel(),
            mold.getChannelArea(),
            mold.getActiveLenght(),
            mold.getHeatExchangeArea(),
            mold.getHeatFlux(),
            mold.getWaterSpeed(),
            mold.getAcceptWaterSpeed(),
            mold.getWaterConsumption()
        );
        moldHistory.add(mold);
        return result;
    }

    private void generateRandom() {
        double width = 1.2 + random.nextDouble() * 0.3;
        double thickness = 0.15 + random.nextDouble() * 0.05;
        double speed = 1.1 + random.nextDouble() * 0.4;
        double diameter = 0.018 + random.nextDouble() * 0.004;
        double wall = 0.008 + random.nextDouble() * 0.004;
        double length = 0.8 + random.nextDouble() * 0.2;

        widthField.setText(String.format(Locale.US, "%.2f", width));
        thicknessField.setText(String.format(Locale.US, "%.3f", thickness));
        speedField.setText(String.format(Locale.US, "%.2f", speed));
        diameterField.setText(String.format(Locale.US, "%.3f", diameter));
        wallField.setText(String.format(Locale.US, "%.3f", wall));
        lengthField.setText(String.format(Locale.US, "%.2f", length));

        machineTypeBox.setSelectedIndex(random.nextInt(3));
    }

    private void generateRandomColling() {
        double carbon = 0.10 + random.nextDouble() * 0.10;
        double manganese = 0.4 + random.nextDouble() * 0.3;
        double silicon = 0.15 + random.nextDouble() * 0.15;
        double phosphorus = 0.01 + random.nextDouble() * 0.02;
        double sulfur = 0.01 + random.nextDouble() * 0.03;
        double nickel = random.nextDouble() * 0.1;
        double liquidCoreLength = 12 + random.nextDouble() * 2;
        int strandCount = 1 + random.nextInt(2);

        carbonField.setText(String.format(Locale.US, "%.2f", carbon));
        manganeseField.setText(String.format(Locale.US, "%.2f", manganese));
        siliconField.setText(String.format(Locale.US, "%.2f", silicon));
        phosphorusField.setText(String.format(Locale.US, "%.3f", phosphorus));
        sulfurField.setText(String.format(Locale.US, "%.3f", sulfur));
        nickelField.setText(String.format(Locale.US, "%.2f", nickel));
        liquidCoreLEngthField.setText(String.format(Locale.US, "%.2f", liquidCoreLength));
        strandCountField.setText(String.valueOf(strandCount));
    }

    private String calculateColling() {
        if (!isNumber(carbonField.getText())
            || !isNumber(manganeseField.getText())
            || !isNumber(siliconField.getText())
            || !isNumber(phosphorusField.getText())
            || !isNumber(sulfurField.getText())
            || !isNumber(nickelField.getText())
            || !isNumber(liquidCoreLEngthField.getText())
            || !strandCountField.getText().matches("[0-9]{1,9}")) {

            JOptionPane.showMessageDialog(this,
                "Проверьте параметры вторичного охлаждения!",
                "Ошибка ввода",
                JOptionPane.ERROR_MESSAGE);

        return null; 
        }

        double width = Double.parseDouble(widthField.getText());
        double thickness = Double.parseDouble(thicknessField.getText());
        double speed = Double.parseDouble(speedField.getText());
        double diameter = Double.parseDouble(diameterField.getText());
        double wall = Double.parseDouble(wallField.getText());
        double length = Double.parseDouble(lengthField.getText());

        double carbon = Double.parseDouble(carbonField.getText());
        double manganese = Double.parseDouble(manganeseField.getText());
        double silicon = Double.parseDouble(siliconField.getText());
        double phosphorus = Double.parseDouble(phosphorusField.getText());
        double sulfur = Double.parseDouble(sulfurField.getText());
        double nickel = Double.parseDouble(nickelField.getText());

        double liquidCoreLength = Double.parseDouble(liquidCoreLEngthField.getText());
        int strandCount = Integer.parseInt(strandCountField.getText());

        Moldcalculator mold = new Moldcalculator(width, thickness, speed, diameter, wall, length);

        mold.setMachineType(machineTypeBox.getSelectedIndex());
        mold.setLimitWaterSpeed(limitWaterSpeedCheck.isSelected());

        Shellcalculator shell = new Shellcalculator(mold, carbon, manganese, silicon, phosphorus, sulfur, nickel);
        CoolingCalculator colling = new CoolingCalculator(mold, shell, liquidCoreLength, strandCount);

        String result = String.format(
            "РАСЧЁТ ЗАТВЕРДЕВАНИЯ ЗАГОТОВКИ%n%n"

            + "Температура ликвидуса: %.2f К%n%n"
            + "Температура солидуса: %.2f К%n%n"
            + "Температура кристаллизации: %.2f К%n%n"
            + "Температура разливки: %.2f °C%n%n"
            + "Температура поверхности заготовки: %.2f °C%n%n"
            + "Температура внутренней стенки: %.2f °C%n%n"
            + "Температура рабочей стенки: %.2f °C%n%n"
            + "Время нахождения в кристаллизаторе: %.2f мин%n%n"
            + "Толщина затвердевшей корочки: %.2f мм%n%n"

            + "РАСЧЁТ ВТОРИЧНОГО ОХЛАЖДЕНИЯ%n%n"

            + "Производительность на ручей: %.2f кг/с%n%n"
            + "Расчётная длина жидкой сердцевины: %.2f м%n%n"
            + "Половина толщины жидкой сердцевины: %.2f мм%n%n"
            + "Теплосодержание на входе: %.2f кДж/кг%n%n"
            + "Теплосодержание на выходе: %.2f кДж/кг%n%n"
            + "Средняя температура поверхности: %.2f °C%n%n"
            + "Длина зоны охлаждения: %.2f м%n%n"
            + "Площадь охлаждения: %.2f м²%n%n"
            + "Тепловая мощность: %.2f кВт%n%n"
            + "Коэффициент теплоотдачи: %.2f Вт/(м²·К)%n%n"
            + "Удельный расход воды: %.2f м³/(м²·ч)%n%n"
            + "Расход воды на ручей: %.2f м³/ч%n%n"
            + "Расход воды по малому радиусу: %.2f м³/ч%n%n"
            + "Расход воды по большому радиусу: %.2f м³/ч%n%n"

            + "РАСЧЁТ ОБОРУДОВАНИЯ%n%n"

            + "Длина первой секции: %.2f м%n%n"
            + "Длина второй секции: %.2f м%n%n"
            + "Длина третьей секции: %.2f м%n%n"
            + "Количество роликовых промежутков первой секции: %d%n%n"
            + "Количество роликовых промежутков второй секции: %d%n%n"
            + "Количество роликовых промежутков третьей секции: %d%n%n"
            + "Общее количество роликовых промежутков: %d%n%n"
            + "Расстояние от форсунки до заготовки: %.3f м%n%n"
            + "Количество форсунок на ручей: %d%n%n"
            + "Расход воды на форсунку: %.2f м³/ч%n%n"
            + "Общий расход воды: %.2f м³/ч%n%n"
            + "Общее количество форсунок: %d",

            shell.getLiquidusTemp(),
            shell.getSolidusTemp(),
            shell.getCristallTemp(),
            shell.getCastingTemperature(),
            shell.getSurfaceTemperatureCelsius(),
            shell.getInnerWallTemperature(),
            shell.getWorkingWallTemperature(),
            shell.getPullingTime(),
            shell.getShellThickness(),

            colling.getProductivity(),
            colling.getCalculatedLiquidCoreLength(),
            colling.getLiquidThickness() * 1000,
            colling.getInputHeatContent(),
            colling.getOutputHeatContent(),
            colling.getAverageTemperature(),
            colling.getCoolingLength(),
            colling.getCoolingArea(),
            colling.getHeatPower(),
            colling.getHeatTransferCoefficient(),
            colling.getSpecificWaterConsumption(),
            colling.getWaterConsumption(),
            colling.getSmallRadiusWaterConsumption(),
            colling.getLargeRadiusWaterConsumption(),

            colling.getFirstSectionLength(),
            colling.getSecondSectionLength(),
            colling.getThirdSectionLength(),
            colling.getFirstRollerCount(),
            colling.getSecondRollerCount(),
            colling.getThirdRollerCount(),
            colling.getTotalRollerCount(),
            colling.getNozzleDistance(),
            colling.getNozzleCount(),
            colling.getNozzleWaterConsumption(),
            colling.getTotalWaterConsumption(),
            colling.getTotalNozzleCount()
        );
        coolingHistory.add(colling);
        return result;
    }

    private void showResult(String result) {
        JFrame resultFrame = new JFrame("Результаты расчёта:");
        resultFrame.setSize(750, 700);
        resultFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        resultFrame.setLocationRelativeTo(this);
        resultFrame.setResizable(true);

        Color bgColor = new Color(239, 214, 221);
        Color fileColor = new Color(245, 239, 242);
        Color buttonColor = new Color(245, 150, 170);

        JPanel resultPanel = new JPanel();
        resultPanel.setBackground(bgColor);
        resultPanel.setLayout(null);
        resultFrame.setContentPane(resultPanel);

        JLabel titLabel = new JLabel("Результаты расчёта:");
        titLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titLabel.setBounds(0, 15, 730, 35);
        resultPanel.add(titLabel);

        JTextArea resultArea = new JTextArea(result);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 18));
        resultArea.setBackground(fileColor);
        resultArea.setEditable(false);
        resultArea.setMargin(new Insets(20, 20, 20, 20));
        resultArea.setFocusable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBounds(25, 65, 685, 525);
        resultPanel.add(scrollPane);

        JButton closeButton = new JButton("Закрыть");
        closeButton.setFont(new Font("Arial", Font.BOLD, 18));
        closeButton.setBackground(buttonColor);
        closeButton.setFocusPainted(true);
        closeButton.setBounds(555, 605, 150, 35);
        resultPanel.add(closeButton);

        closeButton.addActionListener(e -> resultFrame.dispose());
        resultFrame.setVisible(true);

        JButton csvButton = new JButton("Экспорт CSV");
        csvButton.setFont(new Font("Arial", Font.BOLD, 18));
        csvButton.setBackground(buttonColor);
        csvButton.setFocusPainted(false);
        csvButton.setBounds(25, 605, 160, 35);
        resultPanel.add(csvButton);

        csvButton.addActionListener(e -> Export.exportCSV(result));

        JButton xlsxButton = new JButton("Экспорт XLSX");
        xlsxButton.setFont(new Font("Arial", Font.BOLD, 18));
        xlsxButton.setBackground(buttonColor);
        xlsxButton.setFocusPainted(false);
        xlsxButton.setBounds(200, 605, 165, 35);
        resultPanel.add(xlsxButton);

        xlsxButton.addActionListener(e -> Export.exportXLSX(result));

        JButton pdfButton = new JButton("Экспорт PDF");
        pdfButton.setFont(new Font("Arial", Font.BOLD, 18));
        pdfButton.setBackground(buttonColor);
        pdfButton.setFocusPainted(false);
        pdfButton.setBounds(380, 605, 160, 35);
        resultPanel.add(pdfButton);

        pdfButton.addActionListener(e -> Export.exportPDF(result));
    }

    private void generateMoldGroup() {
        int count = getCount(moldCountField);
        String result = "";

        for (int i = 0; i < count; i++) {
            generateRandom();

            String calculation = calculate();

            if (calculation == null) {
                return;
            }

            result += "Набор №" + (i + 1) + "\n\n";
            result += calculation + "\n\n";
        }

        if (count > 0) {
            showResult(result);
        }
    }

    private void generateCollingGroup() {
        int count = getCount(collingCountField);
        String result = "";

        for (int i = 0; i < count; i++) {
            generateRandomColling();

            String calculation = calculateColling();

            if (calculation == null) {
                return;
            }

            result += "Набор №" + (i + 1) + "\n\n";
            result += calculation + "\n\n";
        }

        if (count > 0) {
            showResult(result);
        }
    }

    private String[] readFile() {
        JFileChooser chooser = new JFileChooser();

        chooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы", "txt"));

        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }

        File file = chooser.getSelectedFile();

        try {
            String text = Files.readString(file.toPath());
            return text.trim().split("\\R");

        } catch (IOException e) {
            return null;
        }
    }

    private void loadMold() {
        String[] data = readFile();
        if (data == null || data.length != 7) {
            return;
        }
        if (!data[0].matches("[0-2]")) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            if (!isNumber(data[i])) {
                return;
            }
        }
        machineTypeBox.setSelectedIndex(Integer.parseInt(data[0]));
        widthField.setText(data[1]);
        thicknessField.setText(data[2]);
        speedField.setText(data[3]);
        diameterField.setText(data[4]);
        wallField.setText(data[5]);
        lengthField.setText(data[6]);
    }

    private void loadColling() {
        String[] data = readFile();
        if (data == null || data.length != 8) {
            return;
        }
        for (int i = 0; i < 7; i++) {
            if (!isNumber(data[i])) {
                return;
            }
        }
        if (!data[7].matches("[0-9]{1,9}")) {
            return;
        }
        carbonField.setText(data[0]);
        manganeseField.setText(data[1]);
        siliconField.setText(data[2]);
        phosphorusField.setText(data[3]);
        sulfurField.setText(data[4]);
        nickelField.setText(data[5]);
        liquidCoreLEngthField.setText(data[6]);
        strandCountField.setText(data[7]);
    }
}