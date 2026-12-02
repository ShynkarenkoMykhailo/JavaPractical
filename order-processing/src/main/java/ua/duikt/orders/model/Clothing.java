package ua.duikt.orders.model;

import lombok.Builder;
import lombok.Getter;

/** Одяг. Об'єкти створюються через Lombok-builder: Clothing.builder()...build() */
@Getter
public class Clothing extends Product {

    private final String size;
    private final String material;

    @Builder
    private Clothing(String id, String name, double price, String size, String material) {
        super(id, name, price);
        this.size = size;
        this.material = material;
    }

    @Override
    public String getCategory() {
        return "Одяг";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" (розмір %s, %s)", size, material);
    }
}
