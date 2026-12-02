package practice4;

// Практическая работа 4, задание 2
public class AirTicket extends Ticket {
    private String flightClass;
    private double baggageFee;

    public AirTicket(String number, String passengerName, double basePrice, String date, String flightClass, double baggageFee) {
        super(number, passengerName, basePrice, date);
        this.flightClass = flightClass;
        this.baggageFee = baggageFee;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", самолёт, класс " + flightClass;
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() + baggageFee;
    }
}
