package ua.duikt.automaton;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Automaton diagram = new DiagramAutomaton();
        Automaton fixed = new TestWordAutomaton();

        System.out.printf("%-14s %-10s %-10s%n", "Рядок", "Діаграма", "Виправлений");
        for (String s : List.of("abcTESTabc", "abcTES", "TEST", "", "TTEST", "TETEST", "TESTEST", "test")) {
            System.out.printf("%-14s %-10s %-10s%n", "\"" + s + "\"", diagram.run(s), fixed.run(s));
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("\nВведіть рядок (порожній рядок — вихід):");
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                break;
            }
            System.out.println("Кінцевий стан: " + fixed.run(line));
        }
    }
}
