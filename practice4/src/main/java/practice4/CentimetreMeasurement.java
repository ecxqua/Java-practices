package practice4;

public final class CentimetreMeasurement extends BmiMeasurement {
    public CentimetreMeasurement(double massKg, double centimetres) {
        super(massKg, centimetres / 100);
    }
}
