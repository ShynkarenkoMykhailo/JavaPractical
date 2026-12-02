package ua.duikt.lecture6;

/** Слайд 3: перехоплення ArrayIndexOutOfBoundsException. */
public class StudentGrades {
    public static void main(String[] args) {
        int[] studentGrades = {90, 85, 77, 64, 100};
        try {
            int grade = studentGrades[5]; // спроба отримати 6-й елемент у масиві
            System.out.println("Оцінка: " + grade);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Помилка: некоректний індекс масиву.");
        }
    }
}
