package ru.urfu.student.bmi.app;

import java.util.Scanner;
import java.io.IOException;
import ru.urfu.student.bmi.exception.EmptyHistoryException;
import ru.urfu.student.bmi.model.BmiMeasurement;
import ru.urfu.student.bmi.model.Measurement;
import ru.urfu.student.bmi.model.RectangularPrismSurfaceMeasurement;
import ru.urfu.student.bmi.model.HeightUnit;
import ru.urfu.student.bmi.model.Entry;
import ru.urfu.student.bmi.service.History;

public class ConsoleApp {
    private final History<Entry> bmiHistory;
    private final History<RectangularPrismSurfaceMeasurement> surfaceHistory;

    public ConsoleApp(History<Entry> bmiHistory, History<RectangularPrismSurfaceMeasurement> surfaceHistory) {
        this.bmiHistory = bmiHistory;
        this.surfaceHistory = surfaceHistory;
    }

    public void printMenu() {
        System.out.println("Главное меню:");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.println("5. История измерений");
        System.out.println("6. Площадь поверхности прямоугольного параллелепипеда");
        System.out.print("Выберите пункт меню: ");
    }

    public void showProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Программа рассчитывает ИМТ и площадь поверхности прямоугольного параллелепипеда.");
        System.out.println("Формула расчёта: ИМТ = вес (кг) / (рост (м))^2");
    }

    public void showDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("Разработчица: Давлетшина Юлия");
    }

    private void printResult(Measurement measurement, String label, String unit) {
        System.out.println(label + measurement.calculate() + unit);
    }

    public void performCalculation(Scanner scanner) throws IOException {
        System.out.print("Единицы роста (1 — метры, 2 — сантиметры): ");
        if (!scanner.hasNextLine()) return;
        String unit = scanner.nextLine().trim();
        if (!unit.equals("1") && !unit.equals("2")) {
            System.out.println("Расчёт отменён. Выберите 1 или 2 для единиц роста.");
            return;
        }
        HeightUnit heightUnit = unit.equals("1") ? HeightUnit.METRES : HeightUnit.CENTIMETRES;
        double[] parameters = MeasurementInput.readParameters(scanner, heightUnit.symbol());
        if (parameters == null) {
            System.out.println("Расчёт отменён. Возврат в главное меню.");
            return;
        }
        Entry entry = new Entry(heightUnit, parameters[0], parameters[1]);
        BmiMeasurement measurement = entry.measurement();
        bmiHistory.add(entry);
        printResult(measurement, "Ваш ИМТ составляет: ", "");
    }

    private void showSurfaceArea(Scanner scanner) throws IOException {
        Double length = MeasurementInput.readPositiveDouble(scanner, "Длина в метрах: ", "Длина должна быть положительной.");
        if (length == null) return;
        Double width = MeasurementInput.readPositiveDouble(scanner, "Ширина в метрах: ", "Ширина должна быть положительной.");
        if (width == null) return;
        Double height = MeasurementInput.readPositiveDouble(scanner, "Высота в метрах: ", "Высота должна быть положительной.");
        if (height == null) return;
        RectangularPrismSurfaceMeasurement surface = new RectangularPrismSurfaceMeasurement(length, width, height);
        surfaceHistory.add(surface);
        printResult(surface, "Площадь поверхности: ", " м²");
    }

    private void showHistory(Scanner scanner) {
        System.out.println("1. История ИМТ по возрастанию");
        System.out.println("2. История площади поверхности по возрастанию");
        System.out.println("3. Вернуться в главное меню");
        System.out.print("Выберите пункт: ");
        if (!scanner.hasNextLine()) return;
        try {
            switch (scanner.nextLine().trim()) {
                case "1" -> bmiHistory.sorted().forEach(entry -> System.out.println(entry.measurement()));
                case "2" -> surfaceHistory.sorted().forEach(surface ->
                        printResult(surface, surface + " | Площадь поверхности: ", " м²"));
                case "3" -> { return; }
                default -> System.out.println("Ошибка: выберите 1, 2 или 3.");
            }
        } catch (EmptyHistoryException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private boolean handleCommand(String choice, Scanner scanner) throws IOException {
        switch (choice) {
            case "1" -> performCalculation(scanner);
            case "2" -> showProgramInfo();
            case "3" -> showDeveloperInfo();
            case "4", "выход", "exit" -> {
                System.out.println("Выход из программы. До свидания!");
                return false;
            }
            case "5" -> showHistory(scanner);
            case "6" -> showSurfaceArea(scanner);
            default -> System.out.println("Ошибка: неверный пункт меню! Повторите ввод или выберите 4 для выхода.");
        }
        return true;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Калькулятор ИМТ и площади поверхности");
        while (true) {
            printMenu();
            if (!scanner.hasNextLine()) return;
            try {
                if (!handleCommand(scanner.nextLine().trim(), scanner)) return;
            } catch (IOException ex) {
                System.out.println("Ошибка сохранения: " + ex.getMessage());
            }
            System.out.println();
        }
    }
}
