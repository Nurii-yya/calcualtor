package com.example;

public class Shellcalculator {
    private Moldcalculator mold;

    //Хим состав стали 
    private double carbon;
    private double manganese;
    private double silicon;
    private double phosphorus;
    private double sulfur;
    private double nickel;

    //Постоянные параметры расчета
    private static final double STEEL_CONDUCTIVITY = 27;
    private static final double COPPER_CONDUCTIVITY = 370;
    private static final double HEAT_TRANSFER = 20000;

    private double waterTemp = 40;
    private double wallThickness = 0.04;
    private double overheating = 35;

    //Коэфф затвердевания
    private double surfaceCofficient = 25;
    private double shellCoefficient = 30;

    //Констурктор
    public Shellcalculator(Moldcalculator mold, double carbon, double manganese, double silicon, double phosphorus, double sulfur, double nickel) {
        this.mold = mold;
        this.carbon = carbon;
        this.manganese = manganese;
        this.silicon = silicon;
        this.phosphorus = phosphorus;
        this.sulfur = sulfur;
        this.nickel = nickel;
    }

    public double getLiquidusTemp() { // Температура ликвидус
        return 1812 - 80 * carbon;
    }

    public double getSolidusTemp() { //Температура солидус 
        return 1787 - 156 * carbon;
    }

    public double getCristallTemp() { //Температура кристаллизации 
        if (carbon < 0.2) {
            return getLiquidusTemp();
        }

        else {
            return 0.96 * getLiquidusTemp();
        }
    }

    public double getCarbonCoefficient() {
        if (carbon >= 4) {
            return 100;
        }
        if (carbon >= 3.5) {
            return 91;
        }
        if (carbon >= 3) {
            return 85;
        }
        if (carbon >= 2.5) {
            return 80;
        }
        if (carbon >= 2) {
            return 75;
        }
        if (carbon >= 1) {
            return 70;
        }
        return 65;
    }

    public double getTempDecrease() { // понижение температуры затвердевания

        return getCarbonCoefficient() * carbon + 5 * manganese + 12 * silicon + 30 * phosphorus + 25 * sulfur + 4 * nickel;
    }

    public double getSolidificationTemperature() { //темп разливки стали
        return 1539 - getTempDecrease();
    }

    public double getCastingTemperature() { // темп разливки стали
        return getSolidificationTemperature() + overheating;
    }

    public double getSurfaceTemperature() { // темп поверхности заготовки, K
        return getSolidusTemp() - (mold.getHeatFlux() / (2 * STEEL_CONDUCTIVITY)) * surfaceCofficient * Math.sqrt(mold.getActiveLenght() / mold.getSpeed());
    }

    public double getSurfaceTemperatureCelsius() { // темп поверхности заготовки, C
        return getSurfaceTemperature() - 273.15;
    }

    public double getInnerWallTemperature() { // темп стенки со стороны воды
        return waterTemp + mold.getHeatFlux() * 1000 / HEAT_TRANSFER;
    }

    public double getWorkingWallTemperature() { // темп рабочей поверхности стенки
        return getInnerWallTemperature() + mold.getHeatFlux() * 1000 * wallThickness / COPPER_CONDUCTIVITY;
    }

    public boolean isWallTemperatureValid() { // проверка допустимости температуры стенки
        return getWorkingWallTemperature() <= 300;
    }

    public double getPullingTime() { // время вытягивания заготовки
        return mold.getActiveLenght() / mold.getSpeed();
    }

    public double getShellThickness() { // толщина твердой корочки
        return shellCoefficient * Math.sqrt(getPullingTime());
    }
}
