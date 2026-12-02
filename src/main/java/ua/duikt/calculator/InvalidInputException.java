package ua.duikt.calculator;

/**
 * Власне виключення для некоректних вхідних даних:
 * не число, NaN/нескінченність, від'ємне число під коренем, невідома операція.
 */
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }

    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }
}
