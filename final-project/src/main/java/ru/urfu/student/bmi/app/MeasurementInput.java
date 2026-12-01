package ru.urfu.student.bmi.app;

import java.util.Scanner;
import ru.urfu.student.bmi.exception.InvalidMeasurementException;

final class MeasurementInput {
    private MeasurementInput() {}

    static Double readPositiveDouble(Scanner scanner, String prompt, String errorNonPositive) {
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

    public static double[] readParameters(Scanner scanner, String unitLabel) {
        Double mass = readPositiveDouble(scanner, "Введите вес в кг: ", "Вес должен быть положительным.");
        if (mass == null) return null;
        Double height = readPositiveDouble(scanner, "Введите рост (" + unitLabel + "): ", "Рост должен быть положительным.");
        return height == null ? null : new double[] {mass, height};
    }
}
