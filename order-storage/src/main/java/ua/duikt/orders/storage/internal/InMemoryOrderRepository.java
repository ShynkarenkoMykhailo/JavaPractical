package ua.duikt.orders.storage.internal;

import ua.duikt.orders.model.Order;
import ua.duikt.orders.model.Product;
import ua.duikt.orders.storage.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Потокобезпечне сховище в пам'яті (ConcurrentHashMap).
 * Пакет не експортується — модуль order.threads цей клас не бачить.
 */
public class InMemoryOrderRepository<T extends Product> implements OrderRepository<T> {

    private final Map<String, Order<T>> orders = new ConcurrentHashMap<>();

    @Override
    public void save(Order<T> order) {
        orders.put(order.getId(), order);
    }

    @Override
    public Optional<Order<T>> findById(String id) {
        return Optional.ofNullable(orders.get(id));
    }

    @Override
    public List<Order<T>> findAll() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public List<Order<T>> findBy(Predicate<Order<T>> condition) {
        return orders.values().stream().filter(condition).collect(Collectors.toList());
    }

    @Override
    public int size() {
        return orders.size();
    }
}
