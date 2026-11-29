package ru.urfu.student.library.service;

import ru.urfu.student.library.exception.BookNotFoundException;
import ru.urfu.student.library.model.Book;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public Book findByTitle(String title) throws BookNotFoundException {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        throw new BookNotFoundException("Книга не найдена: " + title);
    }

    public Book getByIndex(int index) {
        if (index < 0 || index >= books.size()) {
            throw new IndexOutOfBoundsException("Индекс вне диапазона: " + index);
        }
        return books.get(index);
    }
}
