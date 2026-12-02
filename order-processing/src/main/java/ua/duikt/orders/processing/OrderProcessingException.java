package ua.duikt.orders.processing;

/** Помилка обробки замовлення (порожнє замовлення, неприпустима сума тощо). */
public class OrderProcessingException extends Exception {

    public OrderProcessingException(String message) {
        super(message);
    }
}
