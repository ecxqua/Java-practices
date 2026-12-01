package ru.urfu.student.library.model;

public enum ItemStatus {
    AVAILABLE("Доступна"),
    BORROWED("Выдана"),
    RESERVED("Забронирована");

    private final String label;

    ItemStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
