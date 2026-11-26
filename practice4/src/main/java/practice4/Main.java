package practice4;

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

        System.out.println("\n=== Задание 3: Библиотека ===");
        LibraryItem item = new Book("Война и мир", 1869, "Л. Толстой", 1225);
        System.out.println("Переменная родительского типа: " + item.getInfo());

        LibraryItem[] items = {
            item,
            new Magazine("Наука и жизнь", 2025, 11)
        };
        for (LibraryItem li : items) {
            System.out.println(li.getInfo());
        }

        Book b1 = new Book("Java", 2024, "Иванов", 300);
        Book b2 = new Book("Java", 2024, "Иванов", 300);
        System.out.println("equals: " + b1.equals(b2) + ", hashCode: " + (b1.hashCode() == b2.hashCode()));
    }
}
