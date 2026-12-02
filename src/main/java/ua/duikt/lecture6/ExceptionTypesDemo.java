package ua.duikt.lecture6;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Слайди 17–18: вбудовані виключення Java.
 * Кожен короткий приклад з таблиць виконується і його виключення перехоплюється.
 * (SecurityManager, IllegalCallerException, LayerInstantiationException у таблиці
 *  позначені як спеціальні випадки — для них окремих прикладів немає.)
 */
public class ExceptionTypesDemo {

    interface Action { void run() throws Exception; }

    enum Day { MONDAY, TUESDAY }

    static abstract class AbstractClass { }

    static void demo(String title, Action action) {
        try {
            action.run();
            System.out.printf("%-34s -> виключення не виникло%n", title);
        } catch (Exception e) {
            System.out.printf("%-34s -> %s%n", title, e.getClass().getSimpleName());
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes", "deprecation"})
    public static void main(String[] args) {
        System.out.println("=== Неперевірені виключення (RuntimeException) ===");
        demo("Ділення на нуль", () -> { int result = 10 / 0; });
        demo("Вихід за межі масиву", () -> { int[] arr = new int[5]; arr[10] = 3; });
        demo("Несумісний тип у масиві", () -> { Object[] arr = new Integer[5]; arr[0] = "string"; });
        demo("Недопустиме приведення", () -> { Object x = Integer.valueOf(0); String y = (String) x; });
        demo("Неіснуюче значення enum", () -> Day.valueOf("SUNDAY"));
        demo("Некоректний аргумент", () -> Thread.sleep(-1));
        demo("notify без монітора", () -> { Object obj = new Object(); obj.notify(); });
        demo("Некоректний стан ітератора", () -> { Iterator it = new ArrayList<>().iterator(); it.remove(); });
        demo("Повторний запуск потоку", () -> { Thread t = new Thread(() -> { }); t.start(); t.start(); });
        demo("Вихід за межі списку", () -> { List list = new ArrayList<>(); list.get(10); });
        demo("Масив з від'ємним розміром", () -> { int[] arr = new int[-5]; });
        demo("Використання null", () -> { String str = null; str.length(); });
        demo("Рядок замість числа", () -> Integer.parseInt("abc"));
        demo("Вихід за межі рядка", () -> { String str = "abc"; str.charAt(5); });
        demo("Непідтримувана операція", () -> { List list = Collections.emptyList(); list.add("x"); });

        System.out.println();
        System.out.println("=== Перевірені виключення ===");
        demo("Клас не знайдено", () -> Class.forName("NonExistentClass"));
        demo("Клонування без Cloneable", () -> new ExceptionTypesDemo().clone());
        demo("Доступ до private-методу", () -> {
            Method method = ReflectionTarget.class.getDeclaredMethod("privateMethod");
            method.invoke(new ReflectionTarget());  // private-метод іншого класу
        });
        demo("Екземпляр абстрактного класу", () -> AbstractClass.class.newInstance());
        demo("Переривання потоку", () -> { Thread.currentThread().interrupt(); Thread.sleep(1000); });
        demo("Поле не існує", () -> { Field field = ReflectionTarget.class.getField("nonExistentField"); });
        demo("Метод не існує", () -> { Method method = ReflectionTarget.class.getMethod("nonExistentMethod"); });
    }
}

/** Окремий (не вкладений) клас: до його private-методу інший клас доступу не має. */
class ReflectionTarget {
    private void privateMethod() { }
}
