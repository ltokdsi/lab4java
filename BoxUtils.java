import java.util.List;

public class BoxUtils {
    private String description;

    public BoxUtils() {
        this.description = "Утилита для работы с коробками чисел";
    }

    public BoxUtils(String description) {
        this.description = description;
    }

    public static double findMax(List<Box<? extends Number>> boxes) {
        if (boxes == null || boxes.isEmpty()) {
            throw new IllegalArgumentException("Список коробок пуст.");
        }

        Double max = null;

        for (Box<? extends Number> box : boxes) {
            if (box != null && box.isFull()) {
                double value = box.get().doubleValue();
                if (max == null || value > max) {
                    max = value;
                }
            }
        }

        if (max == null) {
            throw new IllegalStateException("Все переданные коробки оказались пустыми.");
        }

        return max;
    }

    @Override
    public String toString() {
        return "BoxUtils{" + description + "}";
    }
}