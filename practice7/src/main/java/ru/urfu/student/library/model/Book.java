package ru.urfu.student.library.model;

import ru.urfu.student.library.exception.InvalidYearException;

public class Book {
    private String title;
    private int year;

    public Book(String title, int year) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название книги не может быть пустым");
        }
        if (year < 1400 || year > 2026) {
            throw new InvalidYearException("Недопустимый год издания: " + year);
        }
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}
