package ru.urfu.student.library.model;

import ru.urfu.student.library.exception.InvalidYearException;

public abstract class LibraryItem implements Comparable<LibraryItem> {
    private static final int MIN_YEAR = 1400;
    private static final int MAX_YEAR = 2026;

    private String title;
    private int year;
    private ItemStatus status;

    public LibraryItem(String title, int year, ItemStatus status) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (year < MIN_YEAR || year > MAX_YEAR) {
            throw new InvalidYearException("Некорректный год: " + year);
        }
        this.title = title;
        this.year = year;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public abstract String getCategory();

    @Override
    public int compareTo(LibraryItem other) {
        return Integer.compare(this.year, other.year);
    }

    @Override
    public String toString() {
        return "[" + getCategory() + "] " + title + " (" + year + ") — " + status.getLabel();
    }
}
