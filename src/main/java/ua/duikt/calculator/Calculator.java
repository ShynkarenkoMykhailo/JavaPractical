package ua.duikt.calculator;

/**
 * Калькулятор базових арифметичних операцій.
 * Кожен метод перевіряє вхідні значення і кидає InvalidInputException,
 * якщо значення некоректне; ділення на нуль — ArithmeticException.
 */
public class Calculator {

    public double add(double a, double b) throws InvalidInputException {
        validate(a, b);
        return checkResult(a + b);
    }

    public double subtract(double a, double b) throws InvalidInputException {
        validate(a, b);
        return checkResult(a - b);
    }

    public double multiply(double a, double b) throws InvalidInputException {
        validate(a, b);
        return checkResult(a * b);
    }

    /** Для double ділення на 0 не кидає виключення само, тому перевіряємо явно. */
    public double divide(double a, double b) throws InvalidInputException {
        validate(a, b);
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль неможливе");
        }
        return checkResult(a / b);
    }

    /** Квадратний корінь: число не може бути від'ємним. */
    public double sqrt(double a) throws InvalidInputException {
        validate(a);
        if (a < 0) {
            throw new InvalidInputException("Квадратний корінь з від'ємного числа (" + a + ") не існує");
        }
        return Math.sqrt(a);
    }

    /** Перетворює рядок у число; рядок замість числа — InvalidInputException. */
    public static double parseNumber(String text) throws InvalidInputException {
        if (text == null || text.isBlank()) {
            throw new InvalidInputException("Порожнє значення замість числа");
        }
        try {
            double value = Double.parseDouble(text.trim().replace(',', '.'));
            validate(value);
            return value;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("\"" + text.trim() + "\" не є числом", e);
        }
    }

    private static void validate(double... values) throws InvalidInputException {
        for (double value : values) {
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                throw new InvalidInputException("Некоректне число: " + value);
            }
        }
    }

    private static double checkResult(double result) throws InvalidInputException {
        if (Double.isInfinite(result)) {
            throw new InvalidInputException("Результат виходить за межі типу double");
        }
        return result;
    }
}
