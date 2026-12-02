package ua.duikt.automaton;

/**
 * Автомат точно за діаграмою із завдання.
 * Помилка діаграми: при невідповідному символі автомат завжди повертається в S
 * і «забуває» поточний символ. Якщо цей символ — 'T', він міг бути початком нового
 * слова "TEST", тому рядки на кшталт "TTEST" або "TETEST" не розпізнаються.
 */
public class DiagramAutomaton implements Automaton {

    @Override
    public State next(State state, char c) {
        return switch (state) {
            case S -> c == 'T' ? State.ONE : State.S;
            case ONE -> c == 'E' ? State.TWO : State.S;
            case TWO -> c == 'S' ? State.THREE : State.S;
            case THREE -> c == 'T' ? State.F : State.S;
            case F -> State.F;
        };
    }
}
