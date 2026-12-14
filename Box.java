public class Box<T> {
    private T item;

    public Box() {
        this.item = null;
    }

    public Box(T item) {
        this.item = item;
    }

    // Положить объект в коробку
    public void put(T item) {
        if (!isEmpty()) {
            throw new IllegalStateException("Коробка уже заполнена! Сначала заберите текущий объект.");
        }
        this.item = item;
    }

    // Забрать объект из коробки (ссылка обнуляется)
    public T get() {
        T temp = this.item;
        this.item = null;
        return temp;
    }

    // Проверка на пустоту / заполненность
    public boolean isEmpty() {
        return this.item == null;
    }

    public boolean isFull() {
        return this.item != null;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "Box[пусто]";
        }
        return "Box[" + item + "]";
    }
}