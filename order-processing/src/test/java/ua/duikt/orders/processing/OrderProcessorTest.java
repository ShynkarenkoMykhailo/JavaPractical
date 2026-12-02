package ua.duikt.orders.processing;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ua.duikt.orders.model.Clothing;
import ua.duikt.orders.model.Electronics;
import ua.duikt.orders.model.Order;
import ua.duikt.orders.model.OrderStatus;
import ua.duikt.orders.model.Product;

import java.util.ArrayList;
import java.util.List;

class OrderProcessorTest {

    private static Electronics phone(double price) {
        return Electronics.builder().id("E1").name("Phone").price(price).brand("Acme").warrantyMonths(12).build();
    }

    private static Clothing shirt(double price) {
        return Clothing.builder().id("C1").name("Shirt").price(price).size("M").material("Cotton").build();
    }

    @Test
    void processCompletesValidOrder() throws OrderProcessingException {
        Order<Electronics> order = Order.<Electronics>builder().id("1").customer("Test")
                .item(phone(1000)).item(phone(2000)).build();
        List<Order<Electronics>> done = new ArrayList<>();
        OrderProcessor<Electronics> processor = new OrderProcessor<>(Electronics.class, done::add);

        double total = processor.process(order);

        Assertions.assertEquals(3000.0, total, 1e-9);
        Assertions.assertEquals(OrderStatus.COMPLETED, order.getStatus());
        Assertions.assertEquals(1, done.size(), "Consumer має бути викликаний після обробки");
    }

    @Test
    void discountForThreeOrMoreItems() throws OrderProcessingException {
        Order<Clothing> order = Order.<Clothing>builder().id("2").customer("Test")
                .item(shirt(100)).item(shirt(100)).item(shirt(100)).build();

        Assertions.assertEquals(285.0, new OrderProcessor<>(Clothing.class).process(order), 1e-9);
    }

    @Test
    void emptyOrderIsRejected() {
        Order<Clothing> order = Order.<Clothing>builder().id("3").customer("Test").build();

        Assertions.assertThrows(OrderProcessingException.class, () -> new OrderProcessor<>(Clothing.class).process(order));
        Assertions.assertEquals(OrderStatus.REJECTED, order.getStatus());
    }

    @Test
    void tooExpensiveOrderIsRejected() {
        Order<Electronics> order = Order.<Electronics>builder().id("4").customer("Test").item(phone(600_000)).build();

        Assertions.assertThrows(OrderProcessingException.class, () -> new OrderProcessor<>(Electronics.class).process(order));
    }

    @Test
    void castDetectsWrongProductType() {
        Order<Product> mixed = Order.<Product>builder().id("5").customer("Test").item(phone(10)).item(shirt(10)).build();

        Assertions.assertThrows(ProductTypeMismatchException.class, () -> new OrderProcessor<>(Electronics.class).cast(mixed));
    }

    @Test
    void filterByTypeKeepsOnlyRequestedType() {
        List<Product> products = List.of(phone(1), shirt(2), phone(3));

        List<Electronics> electronics = OrderProcessor.filterByType(products, Electronics.class);

        Assertions.assertEquals(2, electronics.size());
        Assertions.assertTrue(OrderProcessor.filterByType(products, Clothing.class).stream().allMatch(c -> c.getSize().equals("M")));
    }

    @Test
    void negativePriceIsNotAllowed() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> phone(-1));
    }
}
