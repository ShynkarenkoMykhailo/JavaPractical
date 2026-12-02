package ua.duikt.automaton;

/** Скінченний автомат, що читає рядок посимвольно і повертає кінцевий стан. */
public interface Automaton {

    /** Перехід зі стану state при отриманні символу c. */
    State next(State state, char c);

    /** Обробляє весь рядок, починаючи зі стану S. */
    default State run(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }
        State state = State.S;
        for (char c : input.toCharArray()) {
            state = next(state, c);
        }
        return state;
    }

    /** true, якщо в рядку є слово "TEST". */
    default boolean containsTest(String input) {
        return run(input) == State.F;
    }
}
