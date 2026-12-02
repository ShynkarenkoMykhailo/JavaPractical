package ua.duikt.orders.storage;

import ua.duikt.orders.model.Order;
import ua.duikt.orders.model.OrderStatus;
import ua.duikt.orders.model.Product;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/** Сховище замовлень із товарами типу T (T extends Product). */
public interface OrderRepository<T extends Product> {

    void save(Order<T> order);

    Optional<Order<T>> findById(String id);

    List<Order<T>> findAll();

    /** Пошук за умовою, яку передають лямбдою. */
    List<Order<T>> findBy(Predicate<Order<T>> condition);

    default List<Order<T>> findByStatus(OrderStatus status) {
        return findBy(order -> order.getStatus() == status);
    }

    int size();
}
