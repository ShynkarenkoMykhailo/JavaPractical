package ua.duikt.orders.processing;

import lombok.Getter;
import ua.duikt.orders.model.Order;
import ua.duikt.orders.model.OrderStatus;
import ua.duikt.orders.model.Product;
import ua.duikt.orders.processing.internal.OrderValidator;
import ua.duikt.orders.processing.internal.PriceCalculator;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Узагальнений обробник замовлень. T обмежений типом Product,
 * тому обробник працює лише з товарами (електроніка, одяг або нові підтипи).
 *
 * @param <T> тип товарів, з якими працює обробник
 */
public class OrderProcessor<T extends Product> {

    @Getter
    private final Class<T> productType;
    /** Дія після успішної обробки — передається лямбдою або посиланням на метод. */
    private final Consumer<Order<T>> onProcessed;

    public OrderProcessor(Class<T> productType, Consumer<Order<T>> onProcessed) {
        this.productType = productType;
        this.onProcessed = onProcessed;
    }

    public OrderProcessor(Class<T> productType) {
        this(productType, order -> { });
    }

    /**
     * Обробляє замовлення: перевіряє тип усіх товарів, валідує і змінює статус.
     *
     * @throws ProductTypeMismatchException якщо в замовленні є товар іншого типу
     * @throws OrderProcessingException     якщо замовлення некоректне
     */
    public double process(Order<T> order) throws OrderProcessingException {
        order.getItems().forEach(this::checkType);
        order.setStatus(OrderStatus.PROCESSING);
        try {
            OrderValidator.validate(order);
        } catch (OrderProcessingException e) {
            order.setStatus(OrderStatus.REJECTED);
            throw e;
        }
        double total = PriceCalculator.totalWithDiscount(order.getItems());
        order.setStatus(OrderStatus.COMPLETED);
        onProcessed.accept(order);
        return total;
    }

    /**
     * Безпечне приведення «сирого» замовлення до Order&lt;T&gt;.
     * Через стирання типів компілятор цього не гарантує, тому перевіряємо кожен товар.
     */
    @SuppressWarnings("unchecked")
    public Order<T> cast(Order<? extends Product> order) {
        order.getItems().forEach(this::checkType);
        return (Order<T>) order;
    }

    /** Фільтрує товари потрібного типу — лямбда для фільтра і посилання на метод для приведення. */
    public static <P extends Product> List<P> filterByType(List<? extends Product> products, Class<P> type) {
        return products.stream()
                .filter(p -> type.isInstance(p))
                .map(type::cast)
                .collect(Collectors.toList());
    }

    /** Статичний метод для виклику через посилання: orders.forEach(OrderProcessor::printOrder). */
    public static void printOrder(Order<? extends Product> order) {
        System.out.println("  " + order);
    }

    private void checkType(Product product) {
        if (!productType.isInstance(product)) {
            throw new ProductTypeMismatchException(productType, product);
        }
    }
}
