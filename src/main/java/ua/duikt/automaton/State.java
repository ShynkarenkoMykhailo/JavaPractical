package ua.duikt.automaton;

/** Стани автомата: S — початковий, 1..3 — прочитано "T", "TE", "TES", F — слово "TEST" знайдено. */
public enum State {
    S("S"), ONE("1"), TWO("2"), THREE("3"), F("F");

    private final String label;

    State(String label) {
        this.label = label;
    }

    /** Позначення стану як на діаграмі. */
    public String label() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
