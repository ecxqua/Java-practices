package ru.urfu.student.library.app;

import ru.urfu.student.library.model.Book;
import ru.urfu.student.library.service.CsvStorage;

import java.util.List;

// Практическая работа 8: сохранение и загрузка в CSV
public class Main {
    public static void main(String[] args) {
        CsvStorage storage = new CsvStorage("books.csv");
        List<Book> books = storage.load();

        System.out.println("Загружено книг при старте: " + books.size());
        for (Book b : books) {
            System.out.println(" - " + b);
        }

        if (books.isEmpty()) {
            books.add(new Book("Война и мир", "Л. Толстой", 1869));
            books.add(new Book("Мастер и Маргарита", "М. Булгаков", 1967));
            storage.save(books);
            System.out.println("Добавлены начальные книги и сохранены в books.csv");
        } else {
            books.add(new Book("Новая книга #" + (books.size() + 1), "Студент", 2026));
            storage.save(books);
            System.out.println("Добавлена ещё одна книга и сохранена в books.csv");
        }
    }
}
