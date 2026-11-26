package practice4;

// Практическая работа 4, задание 2
public class TrainTicket extends Ticket {
    private int carriage;
    private boolean hasLinen;

    public TrainTicket(String number, String passengerName, double basePrice, String date, int carriage, boolean hasLinen) {
        super(number, passengerName, basePrice, date);
        this.carriage = carriage;
        this.hasLinen = hasLinen;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", поезд, вагон " + carriage;
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() + (hasLinen ? 200.0 : 0.0);
    }
}
