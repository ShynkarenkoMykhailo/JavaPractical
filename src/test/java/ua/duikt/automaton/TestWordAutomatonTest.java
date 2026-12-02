package ua.duikt.automaton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

/** Функціональні тести виправленого автомата. */
class TestWordAutomatonTest {

    private final Automaton automaton = new TestWordAutomaton();

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            // приклади із завдання
            "abcTESTabc, F",
            "abcTES,     3",
            // слово на початку, в кінці, весь рядок
            "TEST,       F",
            "TESTabc,    F",
            "abcTEST,    F",
            // кілька входжень і символи після F
            "TESTTEST,   F",
            "TESTxyzT,   F",
            // незавершене слово: кінцевий стан показує, скільки літер прочитано
            "T,          1",
            "abcT,       1",
            "TE,         2",
            "xxTE,       2",
            "TES,        3",
            // слова немає
            "abc,        S",
            "TEXT,       1",    // остання 'T' знову починає слово
            "TESX,       S",
            "ESTT,       1",
            "test,       S",    // регістр має значення
            "T E S T,    1",
    })
    void functionalCases(String input, String expected) {
        Assertions.assertEquals(expected, automaton.run(input).label());
    }

    @ParameterizedTest(name = "кожен перехід: {0} + ''{1}'' -> {2}")
    @MethodSource("transitions")
    void everyTransition(State from, char c, State to) {
        Assertions.assertEquals(to, automaton.next(from, c));
    }

    static Stream<Arguments> transitions() {
        return Stream.of(
                Arguments.of(State.S, 'T', State.ONE),
                Arguments.of(State.S, 'x', State.S),
                Arguments.of(State.ONE, 'E', State.TWO),
                Arguments.of(State.ONE, 'x', State.S),
                Arguments.of(State.TWO, 'S', State.THREE),
                Arguments.of(State.TWO, 'x', State.S),
                Arguments.of(State.THREE, 'T', State.F),
                Arguments.of(State.THREE, 'x', State.S),
                Arguments.of(State.F, 'x', State.F),
                Arguments.of(State.F, 'T', State.F));
    }

    @Test
    void emptyStringStaysInStartState() {
        Assertions.assertEquals(State.S, automaton.run(""));
    }

    @Test
    void nullIsRejected() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> automaton.run(null));
    }

    @Test
    void cyrillicLetterIsNotLatinT() {
        // "ТEST" з кириличною "Т" — інший символ, слово не розпізнається;
        // остання латинська 'T' лише починає новий пошук (стан 1)
        Assertions.assertEquals(State.ONE, automaton.run("\u0422EST"));
    }
}
