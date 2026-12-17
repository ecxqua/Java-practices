package ru.urfu.student.bmi.app;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import ru.urfu.student.bmi.service.History;
import ru.urfu.student.bmi.io.CsvStorage;

public class Main {
    public static void main(String[] args) {
        Path bmi = Path.of(args.length == 0 ? "measurements.csv" : args[0]).toAbsolutePath().normalize();
        Path surfaces = args.length > 1 ? Path.of(args[1]).toAbsolutePath().normalize()
                : bmi.resolveSibling("surfaces.csv");
        try {
            if (bmi.equals(surfaces) || (Files.exists(bmi) && Files.exists(surfaces)
                    && Files.isSameFile(bmi, surfaces))) {
                System.err.println("Укажите разные файлы для ИМТ и площади поверхности.");
                return;
            }
            var bmiHistory = new History<>(CsvStorage.bmi(bmi));
            var surfaceHistory = new History<>(CsvStorage.surfaces(surfaces));
            new ConsoleApp(bmiHistory, surfaceHistory).run();
        } catch (IOException ex) {
            System.err.println("Ошибка открытия истории: " + ex.getMessage());
        }
    }
}
