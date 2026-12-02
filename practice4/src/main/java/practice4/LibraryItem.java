package practice4;

import java.util.Objects;

// Практическая работа 4, задание 3 (своя предметная область)
public class LibraryItem {
    private String title;
    private int year;

    public LibraryItem(String title, int year) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (year < 1400 || year > 2100) {
            throw new IllegalArgumentException("Некорректный год");
        }
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public String getInfo() {
        return title + " (" + year + ")";
    }

    @Override
    public String toString() {
        return getInfo();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LibraryItem that = (LibraryItem) o;
        return year == that.year && Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, year);
    }
}
