package practice4;

import java.util.Objects;

// Практическая работа 4, задание 2 и 4 (базовый класс)
public class Ticket {
    private String number;
    private String passengerName;
    private double basePrice;
    private String date;

    public Ticket(String number, String passengerName, double basePrice, String date) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
        this.number = number;
        this.passengerName = passengerName;
        this.basePrice = basePrice;
        this.date = date;
    }

    public String getNumber() {
        return number;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return "Билет №" + number + " на имя " + passengerName + ", дата: " + date;
    }

    public double calculateFinalPrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return getDescription() + ", базовая цена: " + basePrice;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return Double.compare(ticket.basePrice, basePrice) == 0
                && Objects.equals(number, ticket.number)
                && Objects.equals(passengerName, ticket.passengerName)
                && Objects.equals(date, ticket.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, passengerName, basePrice, date);
    }
}
