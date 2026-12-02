package ua.duikt.orders.processing.internal;

import ua.duikt.orders.model.Product;

import java.util.List;

/** Внутрішній клас: розрахунок суми зі знижкою 5% від 3 товарів. Не експортується. */
public final class PriceCalculator {

    private PriceCalculator() {
    }

    public static double totalWithDiscount(List<? extends Product> items) {
        double total = items.stream().mapToDouble(Product::getPrice).sum();
        return items.size() >= 3 ? total * 0.95 : total;
    }
}
