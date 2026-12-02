package ru.urfu.student.library.app;

import ru.urfu.student.library.exception.BookNotFoundException;
import ru.urfu.student.library.exception.InvalidYearException;
import ru.urfu.student.library.model.Book;
import ru.urfu.student.library.service.LibraryService;

// Практическая работа 7: пакеты и свои исключения
public class Main {
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        service.addBook(new Book("Война и мир", 1869));
        service.addBook(new Book("Евгений Онегин", 1833));

        // 1. Обычный поиск
        try {
            System.out.println("Найдена: " + service.findByTitle("Война и мир"));
        } catch (BookNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // 2. Проверяемое исключение BookNotFoundException
        try {
            service.findByTitle("Несуществующая книга");
        } catch (BookNotFoundException e) {
            System.out.println("Поймано проверяемое исключение: " + e.getMessage());
        }

        // 3. Непроверяемое исключение InvalidYearException
        try {
            new Book("Будущее", 3000);
        } catch (InvalidYearException e) {
            System.out.println("Поймано непроверяемое исключение: " + e.getMessage());
        }

        // 4. Стандартное исключение IllegalArgumentException
        try {
            new Book("", 2020);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано IllegalArgumentException: " + e.getMessage());
        }

        // 5. Стандартное исключение IndexOutOfBoundsException
        try {
            service.getByIndex(10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Поймано IndexOutOfBoundsException: " + e.getMessage());
        }
    }
}
