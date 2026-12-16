package ru.urfu.student.bmi.app;

import java.util.*;
import java.io.IOException;
import ru.urfu.student.bmi.exception.InvalidMeasurementException;
import ru.urfu.student.bmi.exception.EmptyHistoryException;
import ru.urfu.student.bmi.model.BmiMeasurement;
import ru.urfu.student.bmi.model.Measurement;
import ru.urfu.student.bmi.model.RectangularPrismSurfaceMeasurement;
import ru.urfu.student.bmi.model.HeightUnit;
import ru.urfu.student.bmi.model.Entry;
import ru.urfu.student.bmi.service.History;
import ru.urfu.student.bmi.io.CsvStorage;

public class ConsoleApp {
    private final History history;
    private final CsvStorage storage;

    public ConsoleApp(History history, CsvStorage storage) {
        this.history = history;
        this.storage = storage;
    }

    public void printMenu() {
        System.out.println("Главное меню:");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.println("5. История измерений по возрастанию ИМТ");
        System.out.println("6. Площадь поверхности прямоугольного параллелепипеда");
        System.out.print("Выберите пункт меню: ");
    }

    public void showProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Данная программа рассчитывает ИМТ (индекс массы тела).");
        System.out.println("Формула расчёта: ИМТ = вес (кг) / (рост (м))^2");
    }

    public void showDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("Разработчица: Давлетшина Юлия");
    }

    public Double readPositiveDouble(Scanner scanner, String prompt, String errorNonPositive) {
        System.out.print(prompt);
        while (true) {
            if (!scanner.hasNextLine()) return null;
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("выход") || input.equalsIgnoreCase("exit")) {
                return null;
            }

            try {
                double value = Double.parseDouble(input.replace(',', '.'));
                if (!Double.isFinite(value) || value <= 0) {
                    throw new InvalidMeasurementException(errorNonPositive);
                }
                return value;
            } catch (InvalidMeasurementException ex) {
                System.out.println(ex.getMessage());
                System.out.print(prompt);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: некорректный ввод, ожидается число!");
                System.out.print("Повторите ввод или введите команду выхода ('выход'): ");
            }
        }
    }

    public double[] readParameters(Scanner scanner, String unitLabel) {
        Double mass = readPositiveDouble(scanner, "Введите вес в кг: ", "Вес должен быть положительным.");
        if (mass == null) return null;
        Double height = readPositiveDouble(scanner, "Введите рост (" + unitLabel + "): ", "Рост должен быть положительным.");
        return height == null ? null : new double[] {mass, height};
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
        double[] parameters = readParameters(scanner, heightUnit.symbol());
        if (parameters == null) {
            System.out.println("Расчёт отменён. Возврат в главное меню.");
            return;
        }
        Entry entry = new Entry(heightUnit, parameters[0], parameters[1]);
        BmiMeasurement measurement = entry.measurement();
        storage.saveWith(history, entry);
        printResult(measurement, "Ваш ИМТ составляет: ", "");
    }

    private void showSurfaceArea(Scanner scanner) {
        Double length = readPositiveDouble(scanner, "Длина в метрах: ", "Длина должна быть положительной.");
        if (length == null) return;
        Double width = readPositiveDouble(scanner, "Ширина в метрах: ", "Ширина должна быть положительной.");
        if (width == null) return;
        Double height = readPositiveDouble(scanner, "Высота в метрах: ", "Высота должна быть положительной.");
        if (height == null) return;
        RectangularPrismSurfaceMeasurement surface = new RectangularPrismSurfaceMeasurement(length, width, height);
        printResult(surface, "Площадь поверхности: ", " м²");
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("Данная программа рассчитывает ИМТ (индекс массы тела)\n");

        while (isRunning) {
            printMenu();
            String choice;
            try {
                choice = scanner.nextLine().trim();
            } catch (NoSuchElementException ex) {
                break;
            }

            switch (choice) {
                case "1":
                    try {
                        performCalculation(scanner);
                    } catch (IOException ex) {
                        System.out.println("Ошибка сохранения: " + ex.getMessage());
                    }
                    break;
                case "6":
                    showSurfaceArea(scanner);
                    break;
                case "2":
                    showProgramInfo();
                    break;
                case "3":
                    showDeveloperInfo();
                    break;
                case "5":
                    try {
                        history.sorted().forEach(entry -> System.out.println(entry.measurement()));
                    } catch (EmptyHistoryException ex) {
                        System.out.println(ex.getMessage());
                    }
                    break;
                case "4":
                case "выход":
                case "exit":
                    System.out.println("Выход из программы. До свидания!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Ошибка: неверный пункт меню! Повторите ввод или выберите 4 для выхода.");
                    break;
            }
            System.out.println();
        }
    }
}
