public class Storage<T> {
    private final T item;

    public Storage(T item) {
        this.item = item;
    }

    // Возвращает объект или альтернативу, если хранится null
    public T getOrElse(T alternative) {
        if (this.item == null) {
            return alternative;
        }
        return this.item;
    }

    @Override
    public String toString() {
        return "Storage[" + item + "]";
    }
}