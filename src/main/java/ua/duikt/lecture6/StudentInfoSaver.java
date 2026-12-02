package ua.duikt.lecture6;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

/** Слайд 43: запис імен студентів у файл через FileWriter (режим додавання). */
class StudentInfoSaver {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        try (FileWriter fw = new FileWriter("students.txt", true)) {
            String input;
            do {
                System.out.print("Введіть ім'я студента (stop для завершення): ");
                input = reader.readLine();
                if (input == null) break;
                if (!input.equalsIgnoreCase("stop")) {
                    fw.write(input + "\n"); // записати ім'я студента у файл
                }
            } while (!input.equalsIgnoreCase("stop"));
        } catch (IOException e) {
            System.out.println("Помилка запису: " + e.getMessage());
        }
    }
}
