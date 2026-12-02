package ua.duikt.lecture6;

import java.sql.SQLException;

/** Слайд 15: оголошення виключень через throws. */
class DatabaseManager {
    public static void main(String[] args) {
        try {
            connectToDatabase();
        } catch (SQLException e) {
            System.out.println("Помилка підключення до бази даних.");
            System.out.println("Причина: " + e.getMessage());
        }
    }

    public static void connectToDatabase() throws SQLException {
        // Код, що може викликати SQLException (сервер БД відсутній — імітація)
        System.out.println("Підключення до jdbc:mysql://localhost:3306/university ...");
        throw new SQLException("Сервер бази даних недоступний");
    }
}
