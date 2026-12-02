package ua.duikt.lecture6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/** Слайд 44: читання файлу рядок за рядком через FileReader і BufferedReader. */
class StudentInfoReader {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line); // вивести рядок з файлу
            }
        } catch (IOException e) {
            System.out.println("Помилка читання: " + e.getMessage());
        }
    }
}
