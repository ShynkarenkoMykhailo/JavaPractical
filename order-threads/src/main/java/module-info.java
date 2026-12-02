/**
 * Модуль керування потоками і точка входу програми.
 * Нічого не експортує; використовує лише відкриті пакети двох інших модулів.
 */
module order.threads {
    requires static lombok;
    requires order.storage;   // order.processing підтягується транзитивно
}
