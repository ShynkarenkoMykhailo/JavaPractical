/**
 * Модуль зберігання замовлень. Відкриває лише інтерфейс і фабрику;
 * реалізація в пакеті internal прихована від інших модулів.
 */
module order.storage {
    requires transitive order.processing;   // типи Order/Product є в публічному API сховища

    exports ua.duikt.orders.storage;
}
