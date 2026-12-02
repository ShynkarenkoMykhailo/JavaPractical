package ua.duikt.financeanalyzer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель однієї банківської транзакції.
 * Додатна сума — дохід, від'ємна — витрата.
 * Lombok генерує гетери, сетери, equals/hashCode та toString.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    /** Дата у форматі dd-MM-yyyy. */
    private String date;

    private double amount;

    /** Опис транзакції, він же категорія витрати. */
    private String description;
}
