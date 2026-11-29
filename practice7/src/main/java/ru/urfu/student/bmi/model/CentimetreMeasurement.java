package ru.urfu.student.bmi.model;

public final class CentimetreMeasurement extends BmiMeasurement {
    public CentimetreMeasurement(double massKg, double centimetres) {
        super(massKg, centimetres / 100);
    }
}
