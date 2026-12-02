# Практична робота 4 — Багатопотокова система управління замовленнями

Багатомодульний Maven-проєкт (JPMS), Java 17, Lombok, JavaFaker, JUnit 5.

## Модулі

| Модуль (Maven / JPMS) | Відповідає за | `module-info` |
|---|---|---|
| `order-processing` / `order.processing` | Моделі товарів, замовлення, узагальнений обробник, генерація даних | `exports` model, processing, factory; пакет `processing.internal` **не експортується** |
| `order-storage` / `order.storage` | Зберігання замовлень | `requires transitive order.processing`; `exports` storage; `storage.internal` **не експортується** |
| `order-threads` / `order.threads` | Керування потоками, точка входу `Main` | `requires order.storage`; нічого не експортує |

## Як виконано вимоги

- **Generics з обмеженням `T extends Product`:** `Order<T extends Product>`, `OrderProcessor<T extends Product>`,
  `OrderRepository<T extends Product>`, методи `filterByType`, `FakeProductFactory.order`. Типи `String`, `Integer` тощо не скомпілюються.
- **Виключення для узагальнень:** `ProductTypeMismatchException` — через стирання типів Java не перевіряє `T`
  під час виконання, тому `OrderProcessor.process()` і `cast()` перевіряють кожен товар через `Class<T>`.
  `OrderProcessingException` — порожнє замовлення або перевищення ліміту суми.
- **Lombok `@Builder`:** `Electronics.builder()`, `Clothing.builder()`, `Order.builder()` (з `@Singular`).
- **JavaFaker:** `FakeProductFactory` наповнює товари та замовлення.
- **Лямбди:** завдання для пулу потоків (`pool.submit(() -> handle(...))`), фільтри (`findBy(order -> ...)`),
  дія після обробки (`Consumer<Order<T>>`).
- **Посилання на методи:** `OrderProcessor::printOrder`, `FakeProductFactory::electronics`, `Product::getPrice`,
  `type::cast`, `done::add`, `System.out::println`.
- **Багатопоточність:** `OrderDispatcher` — `ExecutorService` на 3 потоки, `AtomicInteger`/`DoubleAdder` для статистики,
  потокобезпечне сховище на `ConcurrentHashMap`.
- **Контроль доступу:** `InMemoryOrderRepository`, `OrderValidator`, `PriceCalculator` лежать у неекспортованих
  пакетах. Спроба імпорту з іншого модуля не компілюється:
  `package ua.duikt.orders.storage.internal is not visible (… module order.storage, which does not export it)`.
  `Main` додатково показує це під час виконання через `Module.isExported()`.

## Запуск

```bash
mvn install                               # збірка всіх модулів + тести
mvn -pl order-threads exec:java           # запуск Main
```
В IntelliJ: відкрити кореневий `pom.xml`, запустити `order-threads/.../Main`.
