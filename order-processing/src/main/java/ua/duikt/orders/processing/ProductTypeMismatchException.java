package ua.duikt.orders.processing;

/**
 * Виключення для узагальнених типів: товар чи замовлення не відповідає
 * очікуваному типу T (через стирання типів Java не перевіряє це сама під час виконання).
 */
public class ProductTypeMismatchException extends RuntimeException {

    public ProductTypeMismatchException(Class<?> expected, Object actual) {
        super("Очікувався тип " + expected.getSimpleName() + ", отримано "
                + (actual == null ? "null" : actual.getClass().getSimpleName()));
    }
}
