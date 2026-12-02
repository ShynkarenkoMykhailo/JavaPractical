# Практична робота 3 — Калькулятор з обробкою виключень + приклади лекції 6

Maven-проєкт, Java 17, JUnit 5.

## Калькулятор (`ua.duikt.calculator`)

| Клас | Призначення |
|---|---|
| `Calculator` | `add`, `subtract`, `multiply`, `divide` (два `double`), `sqrt`, `parseNumber` — перевірка вхідних даних |
| `InvalidInputException` | Власне перевірене виключення: рядок замість числа, NaN/∞, від'ємне число під коренем, невідома операція, переповнення |
| `Main` | Діалог з користувачем; `try-catch-finally`, у `finally` — «Обробку запиту завершено.» |

Ділення на нуль кидає `ArithmeticException` (для `double` Java сама його не генерує, тому перевірка явна).

Тести (`src/test/java`): `CalculatorTest` (операції, ділення на нуль, рядки замість чисел, власне виключення),
`MainTest` (повідомлення про помилки та виконання блоку `finally`).

## Приклади з лекції 6 (`ua.duikt.lecture6`)

Усі приклади лекції «Обробка виключень і робота з потоками в Java» оформлені як окремі класи з `main`.
Файлові приклади працюють з `source.txt`, `myfile.txt`, `students.txt`, `testdata` у корені проєкту
(в IntelliJ: Working directory = `$PROJECT_DIR$`).
`ShowFile` і `CopyFile` приймають імена файлів аргументами (Run → Edit Configurations → Program arguments).

## Запуск

```bash
mvn test
mvn compile exec:java                                              # калькулятор
mvn compile exec:java -Dexec.mainClass=ua.duikt.lecture6.RWData    # будь-який приклад
```
