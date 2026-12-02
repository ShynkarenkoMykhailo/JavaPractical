package ua.duikt.lecture6;

import java.sql.SQLException;

/**
 * Слайд 14: блок finally виконується завжди.
 * Підключення до БД імітується: для наочності запускаємо два сценарії — з помилкою і без.
 */
class UseFinally {
    static void accessDatabase(boolean fail) {
        try {
            // Відкриття з'єднання з базою даних
            System.out.println("З'єднання з базою даних відкрито.");
            // Випадковий код, що може викликати помилку
            if (fail) {
                throw new SQLException("Таблицю не знайдено");
            }
            System.out.println("Запит виконано успішно.");
        } catch (SQLException e) {
            System.out.println("Помилка при доступі до бази даних.");
        } finally {
            // Закриття з'єднання з базою даних
            System.out.println("З'єднання з базою даних закрито.");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Без помилки ---");
        accessDatabase(false);
        System.out.println("--- З помилкою ---");
        accessDatabase(true);
    }
}
