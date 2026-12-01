package ru.urfu.student.bmi.app;

import java.io.IOException;
import java.nio.file.Path;
import ru.urfu.student.bmi.io.CsvStorage;

public class Main {
    public static void main(String[] args) {
        CsvStorage storage = new CsvStorage(Path.of(args.length == 0 ? "measurements.csv" : args[0]));
        try {
            new ConsoleApp(storage.load(), storage).run();
        } catch (IOException ex) {
            System.err.println("Ошибка открытия истории: " + ex.getMessage());
        }
    }
}
