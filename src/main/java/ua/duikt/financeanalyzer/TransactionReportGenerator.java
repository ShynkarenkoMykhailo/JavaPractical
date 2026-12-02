package ua.duikt.financeanalyzer;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Виведення звітів у консоль.
 * Абстрактний клас зі статичними методами — екземпляр не потрібен.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public abstract class TransactionReportGenerator {

    /** Скільки гривень відповідає одному символу '*' у діаграмах. */
    public static final double STAR_VALUE = 1000.0;

    public static void printBalanceReport(double totalBalance) {
        System.out.printf("Загальний баланс: %.2f грн%n", totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        int place = 1;
        for (Transaction expense : topExpenses) {
            System.out.printf("%2d. %s  %s: %.2f грн%n",
                    place++, expense.getDate(), expense.getDescription(), expense.getAmount());
        }
    }

    public static void printPeriodExpensesReport(String from, String to,
                                                 Optional<Transaction> largest,
                                                 Optional<Transaction> smallest) {
        System.out.println("Витрати за період " + from + " — " + to + ":");
        System.out.println("  найбільша: " + largest.map(TransactionReportGenerator::format).orElse("немає витрат"));
        System.out.println("  найменша:  " + smallest.map(TransactionReportGenerator::format).orElse("немає витрат"));
    }

    /** Текстова діаграма: кожен '*' = STAR_VALUE грн. */
    public static <K> void printExpensesChart(String title, Map<K, Double> sums) {
        System.out.println(title + " (1 * = " + (int) STAR_VALUE + " грн):");
        int width = sums.keySet().stream().mapToInt(k -> k.toString().length()).max().orElse(0);
        sums.forEach((key, sum) -> System.out.printf("  %-" + width + "s | %-30s %.2f грн%n",
                key, buildBar(sum), sum));
    }

    /** Смужка з '*': кількість округлюється, але ненульова сума дає хоча б один символ. */
    public static String buildBar(double sum) {
        if (sum <= 0) {
            return "";
        }
        int stars = (int) Math.max(1, Math.round(sum / STAR_VALUE));
        return "*".repeat(stars);
    }

    private static String format(Transaction t) {
        return String.format("%s  %s: %.2f грн", t.getDate(), t.getDescription(), t.getAmount());
    }
}
