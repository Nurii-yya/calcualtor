
package com.example;

public class CoolingCalculator {

    private Moldcalculator mold;
    private Shellcalculator shell;

    // Постоянные характеристики стали
    private static final double STEEL_DENSITY = 7300;
    private static final double STEEL_HEAT_CAPACITY = 0.678;
    private static final double CRYSTALLIZATION_HEAT = 270;

    // Параметры охлаждения
    private double outputTemperature = 900;
    private double waterTemperature = 20;
    private double initialHeatTransfer = 140;
    private double irrigationCoefficient = 37;

    // Параметры МНЛЗ
    private double liquidCoreLength;
    private double solidificationCoefficient = 340;
    private int strandCount;

    // Средний шаг роликов на участках, м
    private double firstRollerStep = 0.29;
    private double secondRollerStep = 0.41;
    private double thirdRollerStep = 0.52;

    // Параметры форсунок
    private int nozzlesPerSide = 2;
    private int sideCount = 2;
    private double sprayAngle = 100;
    private double geometricDelta = 0;

    // Конструктор
    public CoolingCalculator(Moldcalculator mold,
                             Shellcalculator shell,
                             double liquidCoreLength,
                             int strandCount) {

        this.mold = mold;
        this.shell = shell;
        this.liquidCoreLength = liquidCoreLength;
        this.strandCount = strandCount;
    }

    // 1. Производительность одного ручья, кг/с
    public double getProductivity() {

        return mold.getWidth()
                * mold.getThickness()
                * mold.getSpeed()
                * STEEL_DENSITY / 60;
    }

    // 2. Расчётная глубина лунки жидкой фазы, м
    public double getCalculatedLiquidCoreLength() {

        return solidificationCoefficient
                * Math.pow(mold.getThickness(), 2)
                * mold.getSpeed();
    }

    // 3. Половина толщины жидкой фазы, м
    public double getLiquidThickness() {

        return mold.getThickness() / 2
                - shell.getShellThickness() / 1000;
    }

    // 4. Температура заготовки на входе в ЗВО, °C
    public double getInputTemperature() {

        return shell.getSurfaceTemperatureCelsius();
    }

    // Температура кристаллизации стали, °C
    public double getCrystallizationTemperature() {

        return shell.getCristallTemp()
                - 273.15;
    }

    // 5. Теплосодержание на входе в ЗВО, кДж/кг
    public double getInputHeatContent() {

        double averageTemp = (getInputTemperature()
                + getCrystallizationTemperature()) / 2;

        double halfThickness = mold.getThickness() / 2;

        double solidThickness =
                shell.getShellThickness() / 1000;

        double solidHeat = STEEL_HEAT_CAPACITY
                * averageTemp
                * solidThickness / halfThickness;

        double liquidHeat = getLiquidThickness()
                / halfThickness
                * (CRYSTALLIZATION_HEAT
                + STEEL_HEAT_CAPACITY * averageTemp);

        return solidHeat + liquidHeat;
    }

    // 6. Теплосодержание на выходе из ЗВО, кДж/кг
    public double getOutputHeatContent() {

        return STEEL_HEAT_CAPACITY
                * (outputTemperature
                + getCrystallizationTemperature()) / 2;
    }

    // 7. Средняя температура поверхности, °C
    public double getAverageTemperature() {

        return (getInputTemperature()
                + outputTemperature) / 2;
    }

    // 8. Длина зоны вторичного охлаждения, м
    public double getCoolingLength() {

        return liquidCoreLength - mold.getLength();
    }

    // 9. Площадь поверхности заготовки в ЗВО, м²
    public double getCoolingArea() {

        return mold.getPerimeter()
                * getCoolingLength();
    }

    // 10. Отводимая тепловая мощность, кВт
    public double getHeatPower() {

        return getProductivity()
                * (getInputHeatContent()
                - getOutputHeatContent());
    }

    // 11. Средний коэффициент теплоотдачи, Вт/(м²·К)
    public double getHeatTransferCoefficient() {

        return getHeatPower() * 1000
                / (getCoolingArea()
                * (getAverageTemperature()
                - waterTemperature));
    }

    // 12. Удельный расход воды, м³/(м²·ч)
    public double getSpecificWaterConsumption() {

        return (getHeatTransferCoefficient()
                - initialHeatTransfer)
                / irrigationCoefficient;
    }

    // 13. Расход воды на один ручей, м³/ч
    public double getWaterConsumption() {

        return getSpecificWaterConsumption()
                * getCoolingArea();
    }

    // 14. Расход воды по меньшему радиусу, м³/ч
    public double getSmallRadiusWaterConsumption() {

        return 0.8 * getWaterConsumption() / 1.8;
    }

    // 15. Расход воды по большему радиусу, м³/ч
    public double getLargeRadiusWaterConsumption() {

        return getWaterConsumption() / 1.8;
    }

    // 16. Длина первого участка ЗВО, м
    public double getFirstSectionLength() {

        return 0.2 * getCoolingLength();
    }

    // 17. Длина второго участка ЗВО, м
    public double getSecondSectionLength() {

        return 0.6 * getCoolingLength();
    }

    // 18. Длина третьего участка ЗВО, м
    public double getThirdSectionLength() {

        return 0.2 * getCoolingLength();
    }

    // 19. Количество промежутков первого участка
    public int getFirstRollerCount() {

        return (int) Math.ceil(
                getFirstSectionLength() / firstRollerStep);
    }

    // 20. Количество промежутков второго участка
    public int getSecondRollerCount() {

        return (int) Math.ceil(
                getSecondSectionLength() / secondRollerStep);
    }

    // 21. Количество промежутков третьего участка
    public int getThirdRollerCount() {

        return (int) Math.ceil(
                getThirdSectionLength() / thirdRollerStep);
    }

    // 22. Общее количество межроликовых промежутков
    public int getTotalRollerCount() {

        return getFirstRollerCount()
                + getSecondRollerCount()
                + getThirdRollerCount();
    }

    // 23. Расстояние от форсунки до заготовки, м
    public double getNozzleDistance() {

        return (mold.getWidth() - 2 * geometricDelta)
                / (2 * nozzlesPerSide
                * Math.tan(Math.toRadians(sprayAngle / 2)));
    }

    // 24. Количество форсунок на один ручей
    public int getNozzleCount() {

        return nozzlesPerSide * sideCount
                * getTotalRollerCount();
    }

    // 25. Средний расход воды через форсунку, м³/ч
    public double getNozzleWaterConsumption() {

        return getWaterConsumption() / getNozzleCount();
    }

    // 26. Расход воды на все ручьи, м³/ч
    public double getTotalWaterConsumption() {

        return getWaterConsumption() * strandCount;
    }

    // 27. Общее количество форсунок
    public int getTotalNozzleCount() {

        return getNozzleCount() * strandCount;
    }

    // Проверка температуры на выходе из ЗВО
    public boolean isOutputTemperatureValid() {

        return outputTemperature >= 800;
    }
}
