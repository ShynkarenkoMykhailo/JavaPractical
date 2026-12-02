package ua.duikt.orders.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Singular;

import java.util.List;

/**
 * Замовлення товарів одного типу T. Обмеження T extends Product
 * не дає створити замовлення, наприклад, з рядків чи чисел.
 */
@Getter
@Builder
public class Order<T extends Product> {

    private final String id;
    private final String customer;
    @Singular
    private final List<T> items;
    @Builder.Default
    private volatile OrderStatus status = OrderStatus.NEW;

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /** Загальна сума — посилання на метод Product::getPrice. */
    public double getTotal() {
        return items.stream().mapToDouble(Product::getPrice).sum();
    }

    @Override
    public String toString() {
        return String.format("Замовлення %s (%s): %d тов., %.2f грн, статус %s",
                id, customer, items.size(), getTotal(), status);
    }
}
