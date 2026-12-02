/**
 * Модуль обробки замовлень: моделі товарів, замовлення, узагальнений обробник
 * та генератор тестових даних.
 * Пакет ua.duikt.orders.processing.internal НЕ експортується —
 * інші модулі не можуть звертатися до його класів.
 */
module order.processing {
    requires static lombok;   // лише на етапі компіляції
    requires javafaker;       // автоматичний модуль JavaFaker

    exports ua.duikt.orders.model;
    exports ua.duikt.orders.processing;
    exports ua.duikt.orders.factory;
}
