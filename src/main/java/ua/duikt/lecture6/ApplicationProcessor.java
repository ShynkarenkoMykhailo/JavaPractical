package ua.duikt.lecture6;

import java.util.Scanner;

/** Слайд 6: try з кількома catch при обробці заявок на вступ. */
public class ApplicationProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть кількість заявок: ");
        String input = scanner.nextLine();
        try {
            int numberOfApplications = Integer.parseInt(input);
            // код для обробки заявок
            System.out.println("Прийнято заявок: " + numberOfApplications);
        } catch (NumberFormatException e) {
            System.out.println("Помилка: некоректний формат даних. Введіть число.");
        } catch (Exception e) {
            System.out.println("Невідома помилка: " + e.getMessage());
        }
    }
}
