import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ListUtils {
    private String info;

    public ListUtils() {
        this.info = "Обобщенные методы для работы со списками";
    }

    public ListUtils(String info) {
        this.info = info;
    }

    // 3.1 Функция (преобразование каждого элемента)
    public static <T, P> List<P> applyToList(List<T> list, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    // 3.2 Фильтр (оставляет элементы, прошедшие проверку)
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // 3.3 Сокращение (безопасно для пустого списка — возвращает identity)
    public static <T> T reduce(List<T> list, T identity, BinaryOperator<T> operator) {
        T result = identity;
        for (T item : list) {
            result = operator.apply(result, item);
        }
        return result;
    }

    // 3.4 Коллекционирование (сборка в любую коллекцию/структуру P)
    public static <T, P> P collect(List<T> list, Supplier<P> factory, BiConsumer<P, T> accumulator) {
        P result = factory.get();
        for (T item : list) {
            accumulator.accept(result, item);
        }
        return result;
    }

    @Override
    public String toString() {
        return "ListUtils{" + info + "}";
    }
}