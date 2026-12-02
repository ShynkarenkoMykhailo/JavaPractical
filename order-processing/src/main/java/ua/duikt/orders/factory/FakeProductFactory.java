package ua.duikt.orders.factory;

import com.github.javafaker.Faker;
import ua.duikt.orders.model.Clothing;
import ua.duikt.orders.model.Electronics;
import ua.duikt.orders.model.Order;
import ua.duikt.orders.model.Product;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Наповнення об'єктів випадковими даними через JavaFaker і Lombok-builder. */
public final class FakeProductFactory {

    private static final String[] SIZES = {"XS", "S", "M", "L", "XL"};
    private static final Faker faker = new Faker(new Random(2026));

    private FakeProductFactory() {
    }

    public static Electronics electronics() {
        return Electronics.builder()
                .id(faker.code().ean8())
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 500, 60_000))
                .brand(faker.company().name())
                .warrantyMonths(faker.options().option(6, 12, 24, 36))
                .build();
    }

    public static Clothing clothing() {
        return Clothing.builder()
                .id(faker.code().ean8())
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 200, 5_000))
                .size(faker.options().option(SIZES))
                .material(faker.commerce().material())
                .build();
    }

    /** Замовлення з count товарів; Supplier передається посиланням: FakeProductFactory::clothing. */
    public static <T extends Product> Order<T> order(Supplier<T> productSupplier, int count) {
        List<T> items = Stream.generate(productSupplier).limit(count).collect(Collectors.toList());
        return Order.<T>builder()
                .id("ORD-" + faker.number().digits(5))
                .customer(faker.name().fullName())
                .items(items)
                .build();
    }
}
