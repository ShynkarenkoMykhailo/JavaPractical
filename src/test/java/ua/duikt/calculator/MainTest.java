package ua.duikt.calculator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Перевіряє обробку запитів у Main: повідомлення про помилки і блок finally. */
class MainTest {

    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream output = new ByteArrayOutputStream();

    @BeforeEach
    void captureOutput() {
        System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    private String printed() {
        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    void testCorrectRequest() {
        Assertions.assertEquals("Результат: 8", Main.process("+", "5", "3"));
        Assertions.assertTrue(printed().contains("Обробку запиту завершено."));
    }

    @Test
    void testDivisionByZeroMessage() {
        Assertions.assertEquals("Помилка обчислення: Ділення на нуль неможливе", Main.process("/", "7", "0"));
        Assertions.assertTrue(printed().contains("Обробку запиту завершено."), "finally має виконатися і при помилці");
    }

    @Test
    void testTextInsteadOfNumberMessage() {
        String result = Main.process("*", "два", "3");
        Assertions.assertTrue(result.startsWith("Помилка введення"));
        Assertions.assertTrue(result.contains("\"два\" не є числом"));
        Assertions.assertTrue(printed().contains("Обробку запиту завершено."));
    }

    @Test
    void testNegativeSqrtMessage() {
        Assertions.assertTrue(Main.process("sqrt", "-9", null).startsWith("Помилка введення"));
    }

    @Test
    void testUnknownOperation() {
        Assertions.assertEquals("Помилка введення: Невідома операція: \"%\"", Main.process("%", "1", "2"));
    }
}
