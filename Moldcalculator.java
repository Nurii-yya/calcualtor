package com.example;

public class Moldcalculator {
    
    private double width; // ширина заготовки
    private double thickness; //толщина заготовки
    private double speed; //скорость разливки
    private double diameter; // диаметр канала 
    private double thicknesswall; // тощина стенки
    private double length; // высота кристаллиазтора
    private int machineType = 0;
    private boolean limitWaterSpeed = true;

    public void setMachineType(int machineType) {
        this.machineType = machineType;
    }

    public void setLimitWaterSpeed(boolean limitWaterSpeed) {
        this.limitWaterSpeed = limitWaterSpeed;
    }

    public Moldcalculator(double width, double thickness, double speed, double diameter, double thicknesswall, double length) {
        this.width = width;
        this.thickness = thickness;
        this.speed = speed;
        this.diameter = diameter;
        this.thicknesswall = thicknesswall;
        this.length = length;
    }

    public double getPerimeter() { // периметр кристаллизатора
        return 2 * (width + thickness);
    }

    public double getChannelDistance() { // расстояние между каналами
        return 2 * Math.sqrt(Math.pow(2 * thicknesswall + diameter/2, 2) - Math.pow(thicknesswall + diameter/2, 2));
    }

    public int getCountChannel() { // количество каналов
        double count = getPerimeter() / (getChannelDistance() + diameter);
        return (int) Math.ceil(count / 2) * 2;
    }

    public double getChannelArea() { // общая площадь сечения каналов
        return getCountChannel() * Math.PI * Math.pow(diameter, 2) / 4;
    }

    public double getActiveLenght() { // активная высота кристаллизатора
        return length - 0.1;
    }

    public double getHeatExchangeArea() { // площадь теплообмена
        return getPerimeter() * getActiveLenght();
    }

    public double getHeatFlux() { // ср плотность теплового потока
        switch (machineType) {
            case 0:
                return 953 * Math.pow(speed, 1.0 / 3);
            case 1:
                return 1020 * Math.pow(speed, 0.5);
            case 2:
                return 1190 * Math.pow(speed, 0.5);
            default:
                throw new IllegalArgumentException("Неизвестный тип МНЛЗ");
        }
    }

    private double waterInTemp = 20;
    private double waterOutTemp = 50;

    private static final double WATER_DENSITY = 1000; // плотность воды
    private static final double WATER_HEAT_CAPACITY = 4.187; // теплоемкость воды

    public double getWaterSpeed() { // скорость движения охлажадющей воды
        return (getHeatFlux() * getHeatExchangeArea()) / (getChannelArea() * WATER_HEAT_CAPACITY * WATER_DENSITY * (waterOutTemp - waterInTemp));
    }

    public double getAcceptWaterSpeed() { //принятая скорость движения воды, м/с
        double waterSpeed = getWaterSpeed();

        if (limitWaterSpeed) {
            if (waterSpeed < 2) {
                return 2;
            }

            if (waterSpeed > 5) {
                return 5;
            }
        }

        return waterSpeed;
    }

    public double getWaterConsumption() { //расход охлаждающей воды
        return 3600 * getChannelArea() * getAcceptWaterSpeed();
    }

    public double getSpeed() {
        return speed;
    }

    public double getWidth() {
        return width;
    }

    public double getThickness() {
        return thickness;
    }

    public double getLength() {
        return length;
    }
}
