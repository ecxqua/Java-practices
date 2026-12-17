package ru.urfu.student.bmi.model;

import java.util.Objects;

public final class RectangularPrismSurfaceMeasurement extends Measurement
        implements Comparable<RectangularPrismSurfaceMeasurement> {
    private final double lengthMetres;
    private final double widthMetres;
    private final double heightMetres;

    public RectangularPrismSurfaceMeasurement(double lengthMetres, double widthMetres, double heightMetres) {
        if (!Double.isFinite(lengthMetres) || !Double.isFinite(widthMetres)
                || !Double.isFinite(heightMetres) || lengthMetres <= 0 || widthMetres <= 0 || heightMetres <= 0) {
            throw new IllegalArgumentException("Длина, ширина и высота должны быть конечными положительными числами.");
        }
        this.lengthMetres = lengthMetres;
        this.widthMetres = widthMetres;
        this.heightMetres = heightMetres;
    }

    public double lengthMetres() { return lengthMetres; }
    public double widthMetres() { return widthMetres; }
    public double heightMetres() { return heightMetres; }

    @Override
    public int compareTo(RectangularPrismSurfaceMeasurement other) {
        return Double.compare(calculate(), other.calculate());
    }

    @Override
    public double calculate() {
        return 2 * (lengthMetres * widthMetres + lengthMetres * heightMetres + widthMetres * heightMetres);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof RectangularPrismSurfaceMeasurement surface
                && lengthMetres == surface.lengthMetres && widthMetres == surface.widthMetres
                && heightMetres == surface.heightMetres;
    }

    @Override
    public int hashCode() {
        return Objects.hash(lengthMetres, widthMetres, heightMetres);
    }

    @Override
    public String toString() {
        return "Прямоугольный параллелепипед " + lengthMetres + " × " + widthMetres + " × " + heightMetres + " м";
    }
}
