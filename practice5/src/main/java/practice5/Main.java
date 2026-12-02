package practice5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Практическая работа 5: абстрактные классы и Comparable
public class Main {
    public static void main(String[] args) {
        List<LibraryItem> items = new ArrayList<>();
        items.add(new Book("Преступление и наказание", 1866, "Ф. Достоевский"));
        items.add(new Magazine("Хакер", 2024, 5));
        items.add(new Book("Мастер и Маргарита", 1967, "М. Булгаков"));

        System.out.println("До сортировки:");
        for (LibraryItem item : items) {
            System.out.println(item);
        }

        Collections.sort(items);

        System.out.println("\nПосле сортировки по году (Comparable):");
        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }
}
