package ua.duikt.orders.storage;

import ua.duikt.orders.model.Product;
import ua.duikt.orders.storage.internal.InMemoryOrderRepository;

/**
 * Єдина точка створення сховища. Клієнти отримують інтерфейс OrderRepository,
 * а клас реалізації залишається недоступним поза модулем.
 */
public final class RepositoryFactory {

    private RepositoryFactory() {
    }

    public static <T extends Product> OrderRepository<T> inMemory() {
        return new InMemoryOrderRepository<>();
    }
}
