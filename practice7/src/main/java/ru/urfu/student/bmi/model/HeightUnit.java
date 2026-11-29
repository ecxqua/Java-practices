package ru.urfu.student.bmi.model;

public enum HeightUnit {
    METRES("м"), CENTIMETRES("см");

    private final String symbol;

    HeightUnit(String symbol) { this.symbol = symbol; }
    public String symbol() { return symbol; }

    public BmiMeasurement measurement(double mass, double height) {
        return switch (this) {
            case METRES -> new MetreMeasurement(mass, height);
            case CENTIMETRES -> new CentimetreMeasurement(mass, height);
        };
    }
}
