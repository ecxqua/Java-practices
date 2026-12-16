package practice4;

import practice4.zadanie3.BmiMeasurement;
import practice4.zadanie3.Measurement;
import practice4.zadanie3.RectangularPrismSurfaceMeasurement;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Задание 1: Matrix ===");
        Matrix m = new Matrix(2, 2);
        m.set(0, 0, 1);
        m.set(0, 1, 2);
        m.set(1, 0, 3);
        m.set(1, 1, 4);
        System.out.println("Элементов: " + m.getElementCount() + ", сумма: " + m.sum());
        m.multiply(2);
        m.add(1);
        m.print();

        Matrix second = new Matrix(3, 2);
        second.set(0, 0, 5);
        second.set(1, 1, 6);
        second.set(2, 0, 7);
        System.out.println("Вторая матрица, элементов: " + second.getElementCount()
                + ", сумма: " + second.sum());
        second.multiply(3);
        second.add(-1);
        second.print();
        try {
            second.set(10, 10, 1);
        } catch (IllegalArgumentException ex) {
            System.out.println("Ожидаемая ошибка: " + ex.getMessage());
        }

        System.out.println("\n=== Задание 2 и 4: Билеты ===");
        Ticket[] tickets = {
            new TrainTicket("T1", "Иван", 1500, "2026-12-10", 5, true),
            new TrainTicket("T2", "Анна", 1200, "2026-12-11", 3, false),
            new AirTicket("A1", "Петр", 5000, "2026-12-12", "Эконом", 1000),
            new AirTicket("A2", "Ольга", 9000, "2026-12-13", "Бизнес", 0),
            new TheaterTicket("H1", "Мария", 2000, "2026-12-14", "Партер 5", 150),
            new TheaterTicket("H2", "Сергей", 1800, "2026-12-15", "Балкон 2", 100)
        };

        double totalRevenue = 0;
        for (Ticket t : tickets) {
            System.out.println(t.toString() + " | Итого: " + t.calculateFinalPrice());
            totalRevenue += t.calculateFinalPrice();
        }
        System.out.println("Общая стоимость всех билетов: " + totalRevenue);

        // Задание 3. ИМТ и площадь поверхности через общий тип Measurement.
        Measurement first = new BmiMeasurement(70, 1.75);
        Measurement[] measurements = {first, new RectangularPrismSurfaceMeasurement(2, 3, 4)};
        for (Measurement measurement : measurements) {
            System.out.println(measurement + " | Результат: " + measurement.calculate());
        }
        Measurement copy = new BmiMeasurement(70, 1.75);
        System.out.println("Равны: " + first.equals(copy)
                + ", совпадают хеши: " + (first.hashCode() == copy.hashCode()));
        new ConsoleApp().run();
    }
}
