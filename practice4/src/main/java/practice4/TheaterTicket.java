package practice4;

// Практическая работа 4, задание 2
public class TheaterTicket extends Ticket {
    private String seat;
    private double serviceFee;

    public TheaterTicket(String number, String passengerName, double basePrice, String date, String seat, double serviceFee) {
        super(number, passengerName, basePrice, date);
        this.seat = seat;
        this.serviceFee = serviceFee;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", театр, место " + seat;
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() + serviceFee;
    }
}
