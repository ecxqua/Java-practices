package ru.urfu.student.bmi.model;

import java.util.Objects;
import ru.urfu.student.bmi.exception.InvalidMeasurementException;

public final class BmiMeasurement extends Measurement implements Comparable<BmiMeasurement> {
    private final double massKg;
    private final double height;

    public BmiMeasurement(double massKg, double height) {
        if (!Double.isFinite(massKg) || !Double.isFinite(height) || massKg <= 0 || height <= 0) {
            throw new InvalidMeasurementException("Вес и рост должны быть конечными положительными числами.");
        }
        this.massKg = massKg;
        this.height = height;
    }

    public double massKg() { return massKg; }
    public double heightMetres() { return height; }

    @Override
    public double calculate() {
        return Math.round(massKg / Math.pow(heightMetres(), 2));
    }

    @Override
    public String toString() {
        return massKg + " кг, " + heightMetres() + " м, ИМТ " + calculate();
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof BmiMeasurement m && getClass() == m.getClass()
                && massKg == m.massKg && heightMetres() == m.heightMetres();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), massKg, heightMetres());
    }

    @Override
    public int compareTo(BmiMeasurement other) {
        return Double.compare(calculate(), other.calculate());
    }
}
