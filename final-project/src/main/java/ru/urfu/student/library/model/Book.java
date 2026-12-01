package ru.urfu.student.library.model;

public class Book extends LibraryItem {
    private Author author;

    public Book(String title, int year, ItemStatus status, Author author) {
        super(title, year, status);
        this.author = author;
    }

    public Author getAuthor() {
        return author;
    }

    @Override
    public String getCategory() {
        return "Книга";
    }

    @Override
    public String toString() {
        return super.toString() + ", автор: " + author.name();
    }
}
