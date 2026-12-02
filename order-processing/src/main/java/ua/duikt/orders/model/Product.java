package ua.duikt.orders.model;

import lombok.Getter;

/**
 * Базовий тип усіх товарів. Узагальнені класи системи приймають
 * лише Product або його підтипи (T extends Product).
 */
@Getter
public abstract class Product {

    private final String id;
    private final String name;
    private final double price;

    protected Product(String id, String name, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Ціна не може бути від'ємною: " + price);
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    /** Категорія товару для звітів. */
    public abstract String getCategory();

    @Override
    public String toString() {
        return String.format("%s \"%s\" — %.2f грн", getCategory(), name, price);
    }
}
