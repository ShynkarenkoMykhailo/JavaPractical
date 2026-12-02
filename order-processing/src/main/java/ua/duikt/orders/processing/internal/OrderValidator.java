package ua.duikt.orders.processing.internal;

import ua.duikt.orders.model.Order;
import ua.duikt.orders.model.Product;
import ua.duikt.orders.processing.OrderProcessingException;

/**
 * Внутрішній клас модуля order.processing.
 * Пакет не експортується в module-info, тому інші модулі не мають до нього доступу.
 */
public final class OrderValidator {

    public static final double MAX_ORDER_TOTAL = 500_000;

    private OrderValidator() {
    }

    public static void validate(Order<? extends Product> order) throws OrderProcessingException {
        if (order.getItems().isEmpty()) {
            throw new OrderProcessingException("Замовлення " + order.getId() + " порожнє");
        }
        if (order.getTotal() > MAX_ORDER_TOTAL) {
            throw new OrderProcessingException(String.format(
                    "Сума замовлення %s (%.2f грн) перевищує ліміт %.0f грн",
                    order.getId(), order.getTotal(), MAX_ORDER_TOTAL));
        }
    }
}
