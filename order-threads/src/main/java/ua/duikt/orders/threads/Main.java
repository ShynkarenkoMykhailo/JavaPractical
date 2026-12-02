package ua.duikt.orders.threads;

import ua.duikt.orders.factory.FakeProductFactory;
import ua.duikt.orders.model.Clothing;
import ua.duikt.orders.model.Electronics;
import ua.duikt.orders.model.Order;
import ua.duikt.orders.model.OrderStatus;
import ua.duikt.orders.model.Product;
import ua.duikt.orders.processing.OrderProcessor;
import ua.duikt.orders.processing.ProductTypeMismatchException;
import ua.duikt.orders.storage.OrderRepository;
import ua.duikt.orders.storage.RepositoryFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        // 1. Дані: JavaFaker + Lombok-builder; Supplier передається посиланням на метод
        List<Order<Electronics>> electronicsOrders = new ArrayList<>();
        IntStream.rangeClosed(1, 4).forEach(i -> electronicsOrders.add(FakeProductFactory.order(FakeProductFactory::electronics, i)));
        electronicsOrders.add(Order.<Electronics>builder().id("ORD-EMPTY").customer("Порожнє замовлення").build());

        List<Order<Clothing>> clothingOrders = new ArrayList<>();
        IntStream.rangeClosed(1, 4).forEach(i -> clothingOrders.add(FakeProductFactory.order(FakeProductFactory::clothing, i + 1)));

        System.out.println("=== Згенеровані замовлення ===");
        electronicsOrders.forEach(OrderProcessor::printOrder);      // посилання на статичний метод
        clothingOrders.forEach(OrderProcessor::printOrder);

        // 2. Сховища та обробники; дія після обробки — лямбда
        OrderRepository<Electronics> electronicsRepo = RepositoryFactory.inMemory();
        OrderRepository<Clothing> clothingRepo = RepositoryFactory.inMemory();
        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>(Electronics.class,
                order -> System.out.println("    ✓ сповіщення клієнту: " + order.getCustomer()));
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>(Clothing.class);

        // 3. Багатопотокова обробка
        System.out.println("\n=== Обробка в пулі з 3 потоків ===");
        OrderDispatcher dispatcher = new OrderDispatcher(3);
        dispatcher.submitAll(electronicsOrders, electronicsProcessor, electronicsRepo);
        dispatcher.submitAll(clothingOrders, clothingProcessor, clothingRepo);
        dispatcher.close();

        // 4. Звіт зі сховищ: фільтрація лямбдою, посилання на методи
        System.out.println("\n=== Результати ===");
        System.out.printf("Виконано: %d, відхилено: %d, виручка: %.2f грн%n",
                dispatcher.completedCount(), dispatcher.rejectedCount(), dispatcher.revenue());
        System.out.println("Відхилені замовлення електроніки:");
        electronicsRepo.findByStatus(OrderStatus.REJECTED).forEach(OrderProcessor::printOrder);
        System.out.println("Замовлення одягу дорожчі за 5000 грн:");
        clothingRepo.findBy(order -> order.getTotal() > 5000).forEach(OrderProcessor::printOrder);

        // 5. Фільтрація змішаного списку товарів за типом
        List<Product> catalog = new ArrayList<>();
        electronicsRepo.findAll().forEach(o -> catalog.addAll(o.getItems()));
        clothingRepo.findAll().forEach(o -> catalog.addAll(o.getItems()));
        List<Clothing> clothes = OrderProcessor.filterByType(catalog, Clothing.class);
        System.out.printf("%nУ каталозі %d товарів, з них одягу: %d%n", catalog.size(), clothes.size());
        clothes.stream().limit(3).map(Product::toString).forEach(System.out::println);

        // 6. Виключення для узагальнених типів: змішане замовлення не можна привести до Order<Electronics>
        System.out.println("\n=== Перевірка типів ===");
        Order<Product> mixed = Order.<Product>builder().id("ORD-MIX").customer("Тест")
                .item(FakeProductFactory.electronics()).item(FakeProductFactory.clothing()).build();
        try {
            electronicsProcessor.cast(mixed);
        } catch (ProductTypeMismatchException e) {
            System.out.println("Замовлення " + mixed.getId() + " відхилено: " + e.getMessage());
        }

        // 7. Контроль доступу модулів: внутрішній пакет іншого модуля недоступний
        System.out.println("\n=== Контроль доступу модулів ===");
        checkAccess("ua.duikt.orders.storage.internal.InMemoryOrderRepository");
        checkAccess("ua.duikt.orders.processing.internal.OrderValidator");
        checkAccess("ua.duikt.orders.storage.RepositoryFactory");
    }

    /**
     * Перевіряє, чи експортує модуль пакет класу для модуля order.threads.
     * Для неекспортованого пакета навіть рефлексія не може створити об'єкт.
     */
    private static void checkAccess(String className) {
        try {
            Class<?> type = Class.forName(className);
            Module module = type.getModule();
            boolean exported = module.isExported(type.getPackageName(), Main.class.getModule());
            System.out.printf("  %-24s модуль %-16s %s%n", type.getSimpleName(), module.getName(),
                    exported ? "пакет експортовано — доступ є" : "пакет НЕ експортовано — доступ заборонено");
            if (!exported) {
                try {
                    type.getDeclaredConstructor().newInstance();
                } catch (ReflectiveOperationException e) {
                    System.out.println("      спроба створити об'єкт: " + e.getClass().getSimpleName());
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("  " + className + " — клас не знайдено");
        }
    }
}
