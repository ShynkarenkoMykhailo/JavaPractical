package ua.duikt.financeanalyzer;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Аналіз транзакцій.
 * Абстрактний клас зі статичними методами: список транзакцій передається
 * параметром, тому екземпляр аналізатора створювати не потрібно.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public abstract class TransactionAnalyzer {

    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    public static final DateTimeFormatter MONTH_FORMAT = DateTimeFormatter.ofPattern("MM-yyyy");

    private static final int TOP_LIMIT = 10;

    /** Задача 2: загальний баланс. */
    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    /** Задача 3: кількість транзакцій за місяць, monthYear у форматі MM-yyyy. */
    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            String transactionMonth = parseDate(transaction.getDate()).format(MONTH_FORMAT);
            if (transactionMonth.equals(monthYear)) {
                count++;
            }
        }
        return count;
    }

    /** Задача 5: 10 найбільших витрат (від найбільшої до меншої). */
    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparingDouble(Transaction::getAmount))
                .limit(TOP_LIMIT)
                .collect(Collectors.toList());
    }

    /** Самостійна: найбільша витрата за період (дати включно, формат dd-MM-yyyy). */
    public static Optional<Transaction> findLargestExpense(List<Transaction> transactions, String from, String to) {
        return expensesInPeriod(transactions, from, to)
                .min(Comparator.comparingDouble(Transaction::getAmount));
    }

    /** Самостійна: найменша витрата за період (дати включно, формат dd-MM-yyyy). */
    public static Optional<Transaction> findSmallestExpense(List<Transaction> transactions, String from, String to) {
        return expensesInPeriod(transactions, from, to)
                .max(Comparator.comparingDouble(Transaction::getAmount));
    }

    /** Самостійна: сума витрат (додатне число) по категоріях, за алфавітом. */
    public static Map<String, Double> sumExpensesByCategory(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(Transaction::getDescription, TreeMap::new,
                        Collectors.summingDouble(t -> -t.getAmount())));
    }

    /** Самостійна: сума витрат (додатне число) по місяцях, у хронологічному порядку. */
    public static Map<YearMonth, Double> sumExpensesByMonth(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(t -> YearMonth.from(parseDate(t.getDate())), TreeMap::new,
                        Collectors.summingDouble(t -> -t.getAmount())));
    }

    public static LocalDate parseDate(String date) {
        return LocalDate.parse(date.trim(), DATE_FORMAT);
    }

    private static java.util.stream.Stream<Transaction> expensesInPeriod(List<Transaction> transactions,
                                                                         String from, String to) {
        LocalDate start = parseDate(from);
        LocalDate end = parseDate(to);
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate date = parseDate(t.getDate());
                    return !date.isBefore(start) && !date.isAfter(end);
                });
    }
}
