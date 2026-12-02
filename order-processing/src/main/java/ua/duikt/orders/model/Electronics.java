package ua.duikt.orders.model;

import lombok.Builder;
import lombok.Getter;

/** Електроніка. Об'єкти створюються через Lombok-builder: Electronics.builder()...build() */
@Getter
public class Electronics extends Product {

    private final String brand;
    private final int warrantyMonths;

    @Builder
    private Electronics(String id, String name, double price, String brand, int warrantyMonths) {
        super(id, name, price);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getCategory() {
        return "Електроніка";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" (%s, гарантія %d міс.)", brand, warrantyMonths);
    }
}
