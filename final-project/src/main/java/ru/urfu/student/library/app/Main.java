package ru.urfu.student.library.app;

import ru.urfu.student.library.io.CsvStorage;
import ru.urfu.student.library.service.LibraryService;

// Итоговый проект: консольная библиотека
public class Main {
    public static void main(String[] args) {
        CsvStorage storage = new CsvStorage("library.csv");
        LibraryService service = new LibraryService(storage);
        ConsoleApp app = new ConsoleApp(service);
        app.run();
    }
}
