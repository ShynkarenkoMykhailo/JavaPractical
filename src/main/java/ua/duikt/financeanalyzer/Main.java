package ua.duikt.financeanalyzer;

import java.util.List;

public class Main {

    private static final String DEFAULT_PATH = "https://informer.com.ua/dut/java/pr2.csv";

    public static void main(String[] args) {
        // можна передати свій шлях до файлу або URL першим аргументом
        String filePath = args.length > 0 ? args[0] : DEFAULT_PATH;

        // Задача 1: читання та виведення
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);
        System.out.println("Прочитано транзакцій: " + transactions.size());
        transactions.forEach(System.out::println);
        System.out.println();

        // Задача 2: загальний баланс
        TransactionReportGenerator.printBalanceReport(
                TransactionAnalyzer.calculateTotalBalance(transactions));

        // Задача 3: кількість транзакцій за місяць
        String monthYear = "01-2024";
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear,
                TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear));
        System.out.println();

        // Задача 5: 10 найбільших витрат
        TransactionReportGenerator.printTopExpensesReport(
                TransactionAnalyzer.findTopExpenses(transactions));
        System.out.println();

        // Самостійна: найбільша та найменша витрата за період
        String from = "01-01-2024";
        String to = "31-01-2024";
        TransactionReportGenerator.printPeriodExpensesReport(from, to,
                TransactionAnalyzer.findLargestExpense(transactions, from, to),
                TransactionAnalyzer.findSmallestExpense(transactions, from, to));
        System.out.println();

        // Самостійна: текстові діаграми витрат
        TransactionReportGenerator.printExpensesChart("Витрати по категоріях",
                TransactionAnalyzer.sumExpensesByCategory(transactions));
        System.out.println();
        TransactionReportGenerator.printExpensesChart("Витрати по місяцях",
                TransactionAnalyzer.sumExpensesByMonth(transactions));
    }
}
