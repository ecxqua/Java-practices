package ru.urfu.student.library.app;

import ru.urfu.student.library.exception.BookNotFoundException;
import ru.urfu.student.library.exception.InvalidYearException;
import ru.urfu.student.library.model.Author;
import ru.urfu.student.library.model.Book;
import ru.urfu.student.library.model.ItemStatus;
import ru.urfu.student.library.model.LibraryItem;
import ru.urfu.student.library.model.Magazine;
import ru.urfu.student.library.service.LibraryService;

import java.util.Scanner;

public class ConsoleApp {
    private final LibraryService service;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleApp(LibraryService service) {
        this.service = service;
    }

    public void run() {
        while (true) {
            System.out.println("\n1. Показать все\n2. Добавить книгу\n3. Добавить журнал\n4. Найти по названию\n5. Сортировать по году\n0. Выход");
            System.out.print("Выберите действие: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> showAll();
                case "2" -> addBook();
                case "3" -> addMagazine();
                case "4" -> findItem();
                case "5" -> {
                    service.sortByYear();
                    showAll();
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Неверный выбор, попробуйте снова.");
            }
        }
    }

    private void showAll() {
        if (service.getAllItems().isEmpty()) {
            System.out.println("Библиотека пуста.");
            return;
        }
        for (LibraryItem item : service.getAllItems()) {
            System.out.println(item);
        }
    }

    private void addBook() {
        try {
            System.out.print("Название: ");
            String title = scanner.nextLine();
            System.out.print("Год издания: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Автор: ");
            String authorName = scanner.nextLine();
            System.out.print("Год рождения автора: ");
            int birthYear = Integer.parseInt(scanner.nextLine().trim());

            service.addItem(new Book(title, year, ItemStatus.AVAILABLE, new Author(authorName, birthYear)));
            System.out.println("Книга добавлена.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно ввести целое число.");
        } catch (InvalidYearException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void addMagazine() {
        try {
            System.out.print("Название: ");
            String title = scanner.nextLine();
            System.out.print("Год издания: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Номер выпуска: ");
            int issue = Integer.parseInt(scanner.nextLine().trim());

            service.addItem(new Magazine(title, year, ItemStatus.AVAILABLE, issue));
            System.out.println("Журнал добавлен.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно ввести целое число.");
        } catch (InvalidYearException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void findItem() {
        System.out.print("Введите название: ");
        String title = scanner.nextLine();
        try {
            System.out.println("Найдено: " + service.findByTitle(title));
        } catch (BookNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
