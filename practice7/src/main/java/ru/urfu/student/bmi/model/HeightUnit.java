package ru.urfu.student.bmi.model;

public enum HeightUnit {
    METRES("м"), CENTIMETRES("см");

    private final String symbol;

    HeightUnit(String symbol) { this.symbol = symbol; }
    public String symbol() { return symbol; }

    public BmiMeasurement measurement(double mass, double height) {
        double metres = switch (this) {
            case METRES -> height;
            case CENTIMETRES -> height / 100.0;
        };
        return new BmiMeasurement(mass, metres);
    }
}
