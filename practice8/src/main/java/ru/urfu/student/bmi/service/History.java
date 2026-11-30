package ru.urfu.student.bmi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ru.urfu.student.bmi.model.Entry;
import ru.urfu.student.bmi.exception.EmptyHistoryException;

public class History {
    private final List<Entry> entries = new ArrayList<>();

    public void add(Entry entry) { entries.add(Objects.requireNonNull(entry, "Запись истории обязательна")); }
    public List<Entry> entries() { return List.copyOf(entries); }

    public List<Entry> sorted() throws EmptyHistoryException {
        if (entries.isEmpty()) throw new EmptyHistoryException();
        return entries.stream().sorted().toList();
    }
}
