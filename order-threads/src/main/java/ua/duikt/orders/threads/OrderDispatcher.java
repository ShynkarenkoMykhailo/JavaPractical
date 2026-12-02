package ua.duikt.orders.threads;

import ua.duikt.orders.model.Order;
import ua.duikt.orders.model.OrderStatus;
import ua.duikt.orders.model.Product;
import ua.duikt.orders.processing.OrderProcessingException;
import ua.duikt.orders.processing.OrderProcessor;
import ua.duikt.orders.processing.ProductTypeMismatchException;
import ua.duikt.orders.storage.OrderRepository;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.DoubleAdder;

/**
 * Розподіляє обробку замовлень між потоками пулу.
 * Кожне замовлення обробляється окремим завданням (лямбда Runnable).
 */
public class OrderDispatcher implements AutoCloseable {

    private final ExecutorService pool;
    private final AtomicInteger completed = new AtomicInteger();
    private final AtomicInteger rejected = new AtomicInteger();
    private final DoubleAdder revenue = new DoubleAdder();

    public OrderDispatcher(int threads) {
        this.pool = Executors.newFixedThreadPool(threads, new NamedThreadFactory("order-worker"));
    }

    /** Надсилає замовлення в пул; результат зберігається в repository. */
    public <T extends Product> void submitAll(List<Order<T>> orders, OrderProcessor<T> processor,
                                              OrderRepository<T> repository) {
        orders.forEach(order -> pool.submit(() -> handle(order, processor, repository)));
    }

    private <T extends Product> void handle(Order<T> order, OrderProcessor<T> processor,
                                            OrderRepository<T> repository) {
        String thread = Thread.currentThread().getName();
        try {
            Thread.sleep(50 + order.getItems().size() * 20L);  // імітація тривалої обробки
            double total = processor.process(order);
            revenue.add(total);
            completed.incrementAndGet();
            System.out.printf("[%s] %-12s %s — виконано, до сплати %.2f грн%n",
                    thread, processor.getProductType().getSimpleName(), order.getId(), total);
        } catch (OrderProcessingException | ProductTypeMismatchException e) {
            order.setStatus(OrderStatus.REJECTED);
            rejected.incrementAndGet();
            System.out.printf("[%s] %-12s %s — відхилено: %s%n",
                    thread, processor.getProductType().getSimpleName(), order.getId(), e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            repository.save(order);
        }
    }

    public int completedCount() {
        return completed.get();
    }

    public int rejectedCount() {
        return rejected.get();
    }

    public double revenue() {
        return revenue.sum();
    }

    /** Чекає завершення всіх завдань. */
    @Override
    public void close() throws InterruptedException {
        pool.shutdown();
        if (!pool.awaitTermination(30, TimeUnit.SECONDS)) {
            pool.shutdownNow();
        }
    }
}
