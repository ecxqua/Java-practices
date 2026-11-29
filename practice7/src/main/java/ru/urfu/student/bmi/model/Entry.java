package ru.urfu.student.bmi.model;

import java.util.Objects;

public record Entry(HeightUnit unit, double massKg, double height) implements Comparable<Entry> {
    public Entry {
        Objects.requireNonNull(unit, "Единица роста обязательна");
        unit.measurement(massKg, height);
    }

    public BmiMeasurement measurement() { return unit.measurement(massKg, height); }

    @Override
    public int compareTo(Entry other) {
        return measurement().compareTo(other.measurement());
    }
}
