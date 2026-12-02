package ua.duikt.automaton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Завдання *: рядки зі словом "TEST", які автомат за діаграмою не розпізнає.
 * Причина — після невдалого порівняння автомат іде в S і не враховує, що поточна 'T'
 * може бути початком нового слова.
 */
class BuggyCasesTest {

    private final Automaton diagram = new DiagramAutomaton();
    private final Automaton fixed = new TestWordAutomaton();

    @ParameterizedTest(name = "\"{0}\": діаграма -> {1}, виправлений -> F")
    @CsvSource({
            "TTEST,      1",    // 1 + 'T' -> S, а мало бути 1
            "TETEST,     1",    // 2 + 'T' -> S, а мало бути 1
            "abcTTESTx,  S",
            "TTESTT,     S",
            "TTESTabc,   S",
            "xTETESTx,   S",
    })
    void diagramMissesWordButFixedFindsIt(String input, String diagramResult) {
        Assertions.assertEquals(diagramResult, diagram.run(input).label(), "автомат за діаграмою");
        Assertions.assertEquals(State.F, fixed.run(input), "виправлений автомат");
    }

    /** "TTTEST" діаграма розпізнає випадково: третя 'T' знову запускає пошук із S. */
    @ParameterizedTest(name = "\"{0}\" розпізнають обидва")
    @ValueSource(strings = {"TEST", "abcTESTabc", "TESTEST", "TESSTEST", "TESTTEST", "TTTEST"})
    void bothAgreeWhenThereIsNoOverlap(String input) {
        Assertions.assertEquals(State.F, diagram.run(input));
        Assertions.assertEquals(State.F, fixed.run(input));
    }

    @ParameterizedTest(name = "\"{0}\": обидва -> {1}")
    @CsvSource({"abcTES, 3", "TE, 2", "abc, S", "TESX, S"})
    void bothAgreeWithoutWord(String input, String expected) {
        Assertions.assertEquals(expected, diagram.run(input).label());
        Assertions.assertEquals(expected, fixed.run(input).label());
    }
}
