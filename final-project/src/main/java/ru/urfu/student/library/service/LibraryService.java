package ru.urfu.student.library.service;

import ru.urfu.student.library.exception.BookNotFoundException;
import ru.urfu.student.library.io.CsvStorage;
import ru.urfu.student.library.model.ItemStatus;
import ru.urfu.student.library.model.LibraryItem;

import java.util.Collections;
import java.util.List;

public class LibraryService {
    private final List<LibraryItem> items;
    private final CsvStorage storage;

    public LibraryService(CsvStorage storage) {
        this.storage = storage;
        this.items = storage.load();
    }

    public void addItem(LibraryItem item) {
        items.add(item);
        storage.save(items);
    }

    public List<LibraryItem> getAllItems() {
        return items;
    }

    public LibraryItem findByTitle(String title) throws BookNotFoundException {
        for (LibraryItem item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }
        throw new BookNotFoundException("Издание не найдено: " + title);
    }

    public void changeStatus(String title, ItemStatus newStatus) throws BookNotFoundException {
        LibraryItem item = findByTitle(title);
        item.setStatus(newStatus);
        storage.save(items);
    }

    public void sortByYear() {
        Collections.sort(items);
    }
}
