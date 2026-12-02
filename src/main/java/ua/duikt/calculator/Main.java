package ua.duikt.calculator;

import java.util.Scanner;

public class Main {

    private static final Calculator calculator = new Calculator();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== КАЛЬКУЛЯТОР ===");
        System.out.println("Операції: +  -  *  /  sqrt   (exit — вихід)");

        while (true) {
            System.out.print("\nОперація: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String operation = scanner.nextLine().trim();
            if (operation.equalsIgnoreCase("exit")) {
                System.out.println("До побачення!");
                break;
            }

            System.out.print("Перше число: ");
            String first = scanner.nextLine();
            String second = null;
            if (!operation.equalsIgnoreCase("sqrt")) {
                System.out.print("Друге число: ");
                second = scanner.nextLine();
            }

            process(operation, first, second);
        }
        scanner.close();
    }

    /**
     * Обробляє один запит: виводить і повертає результат або повідомлення про помилку;
     * у блоці finally завжди повідомляє про завершення обробки.
     */
    public static String process(String operation, String first, String second) {
        try {
            double a = Calculator.parseNumber(first);
            double result;
            switch (operation) {
                case "+" -> result = calculator.add(a, Calculator.parseNumber(second));
                case "-" -> result = calculator.subtract(a, Calculator.parseNumber(second));
                case "*" -> result = calculator.multiply(a, Calculator.parseNumber(second));
                case "/" -> result = calculator.divide(a, Calculator.parseNumber(second));
                case "sqrt", "SQRT" -> result = calculator.sqrt(a);
                default -> throw new InvalidInputException("Невідома операція: \"" + operation + "\"");
            }
            return show("Результат: " + format(result));
        } catch (ArithmeticException e) {
            return show("Помилка обчислення: " + e.getMessage());
        } catch (InvalidInputException e) {
            return show("Помилка введення: " + e.getMessage());
        } finally {
            System.out.println("Обробку запиту завершено.");
        }
    }

    private static String show(String message) {
        System.out.println(message);
        return message;
    }

    private static String format(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
