package ua.duikt.calculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    // --- звичайні операції ---

    @Test
    void testAdd() throws InvalidInputException {
        Assertions.assertEquals(7.5, calculator.add(5, 2.5), 1e-9);
    }

    @Test
    void testSubtract() throws InvalidInputException {
        Assertions.assertEquals(-3.0, calculator.subtract(2, 5), 1e-9);
    }

    @Test
    void testMultiply() throws InvalidInputException {
        Assertions.assertEquals(-12.0, calculator.multiply(-3, 4), 1e-9);
    }

    @Test
    void testDivide() throws InvalidInputException {
        Assertions.assertEquals(2.5, calculator.divide(5, 2), 1e-9);
    }

    @Test
    void testSqrt() throws InvalidInputException {
        Assertions.assertEquals(3.0, calculator.sqrt(9), 1e-9);
        Assertions.assertEquals(0.0, calculator.sqrt(0), 1e-9);
    }

    // --- ділення на нуль ---

    @Test
    void testDivideByZeroThrowsArithmeticException() {
        ArithmeticException e = Assertions.assertThrows(ArithmeticException.class,
                () -> calculator.divide(10, 0));
        Assertions.assertEquals("Ділення на нуль неможливе", e.getMessage());
    }

    @Test
    void testZeroDividedByNumberIsAllowed() throws InvalidInputException {
        Assertions.assertEquals(0.0, calculator.divide(0, 5), 1e-9);
    }

    // --- невірні вхідні дані (рядки замість чисел) ---

    @Test
    void testParseTextInsteadOfNumber() {
        Assertions.assertThrows(InvalidInputException.class, () -> Calculator.parseNumber("abc"));
        Assertions.assertThrows(InvalidInputException.class, () -> Calculator.parseNumber("12abc"));
        Assertions.assertThrows(InvalidInputException.class, () -> Calculator.parseNumber(""));
        Assertions.assertThrows(InvalidInputException.class, () -> Calculator.parseNumber(null));
    }

    @Test
    void testParseValidNumbers() throws InvalidInputException {
        Assertions.assertEquals(12.5, Calculator.parseNumber(" 12.5 "), 1e-9);
        Assertions.assertEquals(3.75, Calculator.parseNumber("3,75"), 1e-9);
        Assertions.assertEquals(-4.0, Calculator.parseNumber("-4"), 1e-9);
    }

    // --- власне виключення ---

    @Test
    void testSqrtOfNegativeThrowsInvalidInputException() {
        InvalidInputException e = Assertions.assertThrows(InvalidInputException.class,
                () -> calculator.sqrt(-16));
        Assertions.assertTrue(e.getMessage().contains("від'ємного"));
    }

    @Test
    void testNaNAndInfinityThrowInvalidInputException() {
        Assertions.assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 1));
        Assertions.assertThrows(InvalidInputException.class, () -> calculator.multiply(Double.POSITIVE_INFINITY, 2));
        Assertions.assertThrows(InvalidInputException.class, () -> Calculator.parseNumber("NaN"));
    }

    @Test
    void testOverflowThrowsInvalidInputException() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> calculator.multiply(Double.MAX_VALUE, 10));
    }
}
