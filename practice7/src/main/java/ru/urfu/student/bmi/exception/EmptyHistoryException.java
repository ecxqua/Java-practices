package ru.urfu.student.bmi.exception;

public class EmptyHistoryException extends Exception {
    public EmptyHistoryException() {
        super("История измерений пуста.");
    }
}
