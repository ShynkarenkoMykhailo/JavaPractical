package ua.duikt.financeanalyzer;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

class TransactionAnalyzerTest {

    @Test
    void testCalculateTotalBalance() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-01-2023", 100.0, "Дохід"),
                new Transaction("02-01-2023", -50.0, "Витрата"),
                new Transaction("03-01-2023", 150.0, "Дохід"));

        double result = TransactionAnalyzer.calculateTotalBalance(transactions);

        Assertions.assertEquals(200.0, result, 1e-9, "Розрахунок загального балансу неправильний");
    }

    @Test
    void testCountTransactionsByMonth() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-02-2023", 50.0, "Дохід"),
                new Transaction("15-02-2023", -20.0, "Витрата"),
                new Transaction("05-03-2023", 100.0, "Дохід"));

        Assertions.assertEquals(2, TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023"),
                "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023"),
                "Кількість транзакцій за березень неправильна");
        Assertions.assertEquals(0, TransactionAnalyzer.countTransactionsByMonth(transactions, "04-2023"));
    }

    @Test
    void testFindTopExpenses() {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("01-01-2024", 50000.0, "Зарплата"));
        // 12 витрат: -100, -200, ..., -1200
        for (int i = 1; i <= 12; i++) {
            transactions.add(new Transaction("02-01-2024", -100.0 * i, "Витрата " + i));
        }

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(10, top.size(), "Має бути рівно 10 витрат");
        Assertions.assertEquals(-1200.0, top.get(0).getAmount(), "Першою має бути найбільша витрата");
        Assertions.assertEquals(-300.0, top.get(9).getAmount(), "Останньою має бути десята за величиною");
        Assertions.assertTrue(top.stream().allMatch(t -> t.getAmount() < 0), "Доходи не повинні потрапляти в список");
    }

    @Test
    void testFindTopExpensesWhenLessThanTen() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-01-2024", -10.0, "A"),
                new Transaction("01-01-2024", 500.0, "Дохід"),
                new Transaction("01-01-2024", -30.0, "B"));

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(2, top.size());
        Assertions.assertEquals("B", top.get(0).getDescription());
    }

    @Test
    void testLargestAndSmallestExpenseInPeriod() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("31-12-2023", -9000.0, "Поза періодом"),
                new Transaction("01-01-2024", -300.0, "Продукти"),
                new Transaction("15-01-2024", -4200.0, "Оренда"),
                new Transaction("20-01-2024", 25000.0, "Зарплата"),
                new Transaction("31-01-2024", -45.0, "Кава"),
                new Transaction("01-02-2024", -7000.0, "Поза періодом"));

        Optional<Transaction> largest = TransactionAnalyzer.findLargestExpense(transactions, "01-01-2024", "31-01-2024");
        Optional<Transaction> smallest = TransactionAnalyzer.findSmallestExpense(transactions, "01-01-2024", "31-01-2024");

        Assertions.assertEquals("Оренда", largest.orElseThrow().getDescription());
        Assertions.assertEquals("Кава", smallest.orElseThrow().getDescription());
        Assertions.assertTrue(TransactionAnalyzer.findLargestExpense(transactions, "01-03-2024", "31-03-2024").isEmpty());
    }

    @Test
    void testSumExpensesByCategoryAndMonth() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("03-01-2024", -300.0, "Продукти"),
                new Transaction("10-01-2024", -200.0, "Продукти"),
                new Transaction("15-01-2024", -4000.0, "Оренда"),
                new Transaction("20-01-2024", 25000.0, "Зарплата"),
                new Transaction("02-02-2024", -1500.0, "Продукти"));

        Map<String, Double> byCategory = TransactionAnalyzer.sumExpensesByCategory(transactions);
        Map<YearMonth, Double> byMonth = TransactionAnalyzer.sumExpensesByMonth(transactions);

        Assertions.assertEquals(2000.0, byCategory.get("Продукти"), 1e-9);
        Assertions.assertEquals(4000.0, byCategory.get("Оренда"), 1e-9);
        Assertions.assertFalse(byCategory.containsKey("Зарплата"), "Доходи не є витратами");
        Assertions.assertEquals(4500.0, byMonth.get(YearMonth.of(2024, 1)), 1e-9);
        Assertions.assertEquals(1500.0, byMonth.get(YearMonth.of(2024, 2)), 1e-9);
    }

    @Test
    void testBuildBar() {
        Assertions.assertEquals("****", TransactionReportGenerator.buildBar(4200.0));
        Assertions.assertEquals("*", TransactionReportGenerator.buildBar(89.99), "Ненульова сума має давати хоча б один символ");
        Assertions.assertEquals("", TransactionReportGenerator.buildBar(0.0));
    }
}
