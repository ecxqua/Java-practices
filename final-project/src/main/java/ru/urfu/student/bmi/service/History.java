package ru.urfu.student.bmi.service;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import ru.urfu.student.bmi.exception.EmptyHistoryException;
import ru.urfu.student.bmi.io.CsvStorage;

public class History<T extends Comparable<T>> {
    private final List<T> entries;
    private final CsvStorage<T> storage;

    public History(CsvStorage<T> storage) throws IOException {
        this.storage = storage;
        this.entries = storage.load();
    }

    public void add(T entry) throws IOException {
        Objects.requireNonNull(entry, "Запись истории обязательна");
        storage.saveWith(entries, entry);
        entries.add(entry);
    }

    public List<T> sorted() throws EmptyHistoryException {
        if (entries.isEmpty()) throw new EmptyHistoryException();
        return entries.stream().sorted().toList();
    }
}
