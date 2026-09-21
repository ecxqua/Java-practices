import java.util.Scanner;

public class Zadanie4 {
    public static void main(String[] args) {
        System.out.println("Данная программа рассчитывает ИМТ (индекс массы тела)");

        System.out.println("Введите вес в кг: ");
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();

        if (m == 0 | m < 0) {
            System.out.print("Ошибка: вес не может быть меньше или равен нулю! ");
            return;
        }
        System.out.print("Введите рост в метрах: ");
        double h = scanner.nextDouble();

        if (h == 0 | h < 0) {
            System.out.print("Ошибка: рост не может быть меньше или равен нулю! ");
            return;
        }

        double i = Math.round(m / Math.pow(h, 2));

        System.out.print("Ваш ИМТ составляет: " + i);
    }
}
