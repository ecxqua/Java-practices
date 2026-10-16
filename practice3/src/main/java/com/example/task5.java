package com.example;

import java.util.Scanner;

public class task5 {

    public static double calculate(double[] parameters) {
        return Math.round(parameters[0] / Math.pow(parameters[1], 2));
    }

    public static void printMenu() {
        System.out.println("Главное меню:");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.print("Выберите пункт меню: ");
    }

    public static void showProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Данная программа рассчитывает ИМТ (индекс массы тела).");
        System.out.println("Формула расчёта: ИМТ = вес (кг) / (рост (м))^2");
    }

    public static void showDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("Разработчица: Давлетшина Юлия");
    }

    private static boolean isPositiveFinite(double value) {
        return Double.isFinite(value) && value > 0;
    }

    public static Double readPositiveDouble(Scanner scanner, String prompt, String errorNonPositive) {
        System.out.print(prompt);
        while (true) {
            if (!scanner.hasNextLine()) return null;
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("выход") || input.equalsIgnoreCase("exit")) {
                return null;
            }

            try {
                double value = Double.parseDouble(input.replace(',', '.'));
                if (!isPositiveFinite(value)) {
                    System.out.println(errorNonPositive);
                    System.out.print("Повторите ввод или введите команду выхода ('выход'): ");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: некорректный ввод, ожидается число!");
                System.out.print("Повторите ввод или введите команду выхода ('выход'): ");
            }
        }
    }

    public static double[] readParameters(Scanner scanner) {
        Double mass = readPositiveDouble(scanner, "Введите вес в кг: ", "Вес должен быть положительным.");
        if (mass == null) return null;
        Double height = readPositiveDouble(scanner, "Введите рост в метрах: ", "Рост должен быть положительным.");
        return height == null ? null : new double[] {mass, height};
    }

    public static void printResult(double result) {
        System.out.println("Ваш ИМТ составляет: " + result);
    }

    public static void performCalculation(Scanner scanner) {
        double[] parameters = readParameters(scanner);
        if (parameters == null) {
            System.out.println("Расчёт отменён. Возврат в главное меню.");
            return;
        }
        printResult(calculate(parameters));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("Данная программа рассчитывает ИМТ (индекс массы тела)\n");

        while (isRunning) {
            printMenu();
            if (!scanner.hasNextLine()) break;
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    performCalculation(scanner);
                    break;
                case "2":
                    showProgramInfo();
                    break;
                case "3":
                    showDeveloperInfo();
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
