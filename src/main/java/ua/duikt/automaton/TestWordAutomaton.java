package ua.duikt.automaton;

/**
 * Виправлений автомат (завдання *).
 * Якщо в станах 1 і 2 приходить 'T', автомат переходить у стан 1, а не в S:
 * ця 'T' може бути першою літерою нового входження "TEST".
 * Для стану 3 окремий перехід не потрібен: 'T' там і так веде в F.
 */
public class TestWordAutomaton implements Automaton {

    @Override
    public State next(State state, char c) {
        return switch (state) {
            case S -> c == 'T' ? State.ONE : State.S;
            case ONE -> c == 'E' ? State.TWO : restart(c);
            case TWO -> c == 'S' ? State.THREE : restart(c);
            case THREE -> c == 'T' ? State.F : State.S;
            case F -> State.F;
        };
    }

    /** Повернення після невідповідного символу з урахуванням того, що він може почати нове слово. */
    private static State restart(char c) {
        return c == 'T' ? State.ONE : State.S;
    }
}
