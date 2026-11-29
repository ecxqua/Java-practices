package ru.urfu.student.bmi.model;

import java.util.Objects;

public final class SurfaceMeasurement extends Measurement {
    private final double lengthMetres;
    private final double widthMetres;

    public SurfaceMeasurement(double lengthMetres, double widthMetres) {
        if (!Double.isFinite(lengthMetres) || !Double.isFinite(widthMetres)
                || lengthMetres <= 0 || widthMetres <= 0) {
            throw new IllegalArgumentException("Длина и ширина должны быть конечными положительными числами.");
        }
        this.lengthMetres = lengthMetres;
        this.widthMetres = widthMetres;
    }

    @Override
    public double calculate() {
        return lengthMetres * widthMetres;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof SurfaceMeasurement surface
                && lengthMetres == surface.lengthMetres && widthMetres == surface.widthMetres;
    }

    @Override
    public int hashCode() {
        return Objects.hash(lengthMetres, widthMetres);
    }

    @Override
    public String toString() {
        return "Прямоугольник " + lengthMetres + " × " + widthMetres + " м";
    }
}
