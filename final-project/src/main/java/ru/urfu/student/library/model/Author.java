package ru.urfu.student.library.model;

public record Author(String name, int birthYear) implements Comparable<Author> {
    @Override
    public int compareTo(Author other) {
        return this.name.compareTo(other.name);
    }
}
