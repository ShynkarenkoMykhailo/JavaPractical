# Практична робота 2 — «Фінансовий аналізатор»

Maven-проєкт для аналізу банківських транзакцій з CSV-файлу
(`https://informer.com.ua/dut/java/pr2.csv`). Java 17, Lombok, JUnit 5.

## Структура

| Клас | Призначення |
|---|---|
| `Transaction` | Модель транзакції (дата, сума, опис). Lombok: `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor` |
| `source.TransactionDataSource` | Джерело даних: повертає рядки, не знаючи про їх формат (задача 1.2*) |
| `source.UrlDataSource`, `source.FileDataSource` | Читання з URL та з локального файлу (Lombok: `@RequiredArgsConstructor`, `@Getter`) |
| `TransactionParser` | Перетворення CSV-рядків у `Transaction`, пропуск заголовка й некоректних рядків |
| `TransactionCSVReader` | Читання транзакцій за шляхом або з будь-якого джерела |
| `TransactionAnalyzer` | Баланс, кількість за місяць, 10 найбільших витрат, найбільша/найменша витрата за період, суми по категоріях і місяцях |
| `TransactionReportGenerator` | Виведення звітів і текстових діаграм (`1 * = 1000 грн`) |
| `Main` | Запуск аналізу та звітів |

`TransactionCSVReader`, `TransactionAnalyzer`, `TransactionReportGenerator` (і `TransactionParser`)
стану не мають, тому переписані як **абстрактні класи зі статичними методами**: список транзакцій
передається параметром, і створювати екземпляри цих класів не потрібно
(конструктор приватний — `@NoArgsConstructor(access = AccessLevel.PRIVATE)`).

## Самостійна робота

- Тести читання CSV (`TransactionCSVReaderTest`) і 10 найбільших витрат (`TransactionAnalyzerTest`).
- `findLargestExpense` / `findSmallestExpense` — найбільша та найменша витрата за період.
- `sumExpensesByCategory` / `sumExpensesByMonth` + `printExpensesChart` — текстовий звіт із символами `*`.

## Запуск

```bash
mvn test                 # тести
mvn compile exec:java    # програма (за замовчуванням читає CSV за посиланням)
```

Шлях до іншого файлу можна передати першим аргументом:
`mvn compile exec:java -Dexec.args="data/my.csv"`.
