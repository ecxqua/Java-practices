package ru.urfu.student.bmi.model;

import java.util.Objects;

public final class SurfaceMeasurement extends Measurement {
    private final double radiusMetres;
    private final double heightMetres;

    public SurfaceMeasurement(double radiusMetres, double heightMetres) {
        if (!Double.isFinite(radiusMetres) || !Double.isFinite(heightMetres)
                || radiusMetres <= 0 || heightMetres <= 0) {
            throw new IllegalArgumentException("Радиус и высота должны быть конечными положительными числами.");
        }
        this.radiusMetres = radiusMetres;
        this.heightMetres = heightMetres;
    }

    @Override
    public double calculate() {
        return 2 * Math.PI * radiusMetres * (radiusMetres + heightMetres);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof SurfaceMeasurement surface
                && radiusMetres == surface.radiusMetres && heightMetres == surface.heightMetres;
    }

    @Override
    public int hashCode() {
        return Objects.hash(radiusMetres, heightMetres);
    }

    @Override
    public String toString() {
        return "Цилиндр: радиус " + radiusMetres + " м, высота " + heightMetres + " м";
    }
}
