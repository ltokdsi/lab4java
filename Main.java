import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nЛабораторная работа №4 (вариант 10)");
            System.out.println("1. Задание 1.1 — Обобщенная коробка (Box)");
            System.out.println("2. Задание 1.2 — Хранилище без null (Storage)");
            System.out.println("3. Задание 2.2 — Поиск максимума среди коробок");
            System.out.println("4. Задание 3.1 — Функция (map)");
            System.out.println("5. Задание 3.2 — Фильтр (filter)");
            System.out.println("6. Задание 3.3 — Сокращение (reduce)");
            System.out.println("7. Задание 3.4 — Коллекционирование (collect)");
            System.out.println("0. Выход");

            int choice = readInt("Выберите пункт меню: ");

            switch (choice) {
                case 1 -> task1_1();
                case 2 -> task1_2();
                case 3 -> task2_2();
                case 4 -> task3_1();
                case 5 -> task3_2();
                case 6 -> task3_3();
                case 7 -> task3_4();
                case 0 -> {
                    System.out.println("Программа завершена.");
                    return;
                }
                default -> System.out.println("Неверный пункт меню. Попробуйте снова.");
            }
        }
    }

    // Задание 1.1
    private static void task1_1() {
        System.out.println("\nЗадание 1.1: Обобщенная коробка");
        Box<Integer> box = new Box<>();
        int value = readInt("Введите целое число для коробки): ");
        box.put(value);
        System.out.println("Состояние коробки: " + box);

        // Проверка защиты от перезаписи
        try {
            System.out.println("Пробуем положить второе число в полную коробку");
            box.put(999);
        } catch (IllegalStateException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        // Передаем коробку в метод, извлекаем и выводим
        extractAndPrintBox(box);
        System.out.println("Состояние коробки после извлечения: " + box);
    }

    private static void extractAndPrintBox(Box<Integer> box) {
        Integer extracted = box.get();
        System.out.println("Извлеченное значение из метода: " + extracted);
    }

    // Задание 1.2
    private static void task1_2() {
        System.out.println("\nЗадание 1.2: Хранилище без null");

        System.out.println("1) Хранилище чисел с null:");
        int alt1 = readInt("  Введите альтернативу (по условию 0): ");
        Storage<Integer> s1 = new Storage<>(null);
        printStorage(s1, alt1);

        System.out.println("2) Хранилище чисел с числом:");
        int val2 = readInt("  Введите число (по условию 99): ");
        int alt2 = readInt("  Введите альтернативу (по условию -1): ");
        Storage<Integer> s2 = new Storage<>(val2);
        printStorage(s2, alt2);

        System.out.println("3) Хранилище строк с null:");
        String alt3 = readString("  Введите альтернативу (по условию default): ");
        Storage<String> s3 = new Storage<>(null);
        printStorage(s3, alt3);

        System.out.println("4) Хранилище строк со строкой:");
        String val4 = readString("  Введите строку (по условию hello): ");
        String alt4 = readString("  Введите альтернативу (по условию hello world): ");
        Storage<String> s4 = new Storage<>(val4);
        printStorage(s4, alt4);
    }

    private static <T> void printStorage(Storage<T> storage, T alternative) {
        System.out.println("  " + storage + " -> результат: " + storage.getOrElse(alternative));
    }

    // Задание 2.2
    private static void task2_2() {
        System.out.println("\nЗадание 2.2: Поиск максимума среди коробок");
        List<Box<? extends Number>> boxes = new ArrayList<>();

        int count = readPositiveOrZeroInt("Сколько коробок создать? ");
        for (int i = 0; i < count; i++) {
            System.out.println("Коробка " + (i + 1) + ": выберите тип (1 - Integer, 2 - Double, 3 - пустая)");
            int type = readInt("  Тип: ");
            if (type == 1) {
                boxes.add(new Box<>(readInt("  Введите Integer: ")));
            } else if (type == 2) {
                boxes.add(new Box<>(readDouble("  Введите Double: ")));
            } else {
                boxes.add(new Box<Integer>());
            }
        }

        try {
            double max = BoxUtils.findMax(boxes);
            System.out.println("Максимальное значение: " + max);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Задание 3.1
    private static void task3_1() {
        System.out.println("\nЗадание 3.1: Функция");

        // 1. Длины строк
        List<String> strings = readStringList("1) Количество строк (например, 3: qwerty, asdfg, zx): ");
        List<Integer> lengths = ListUtils.applyToList(strings, s -> s.length());
        System.out.println("Длины строк: " + lengths);

        // 2. Модули чисел
        List<Integer> numbers = readIntList("2) Количество чисел (например, 3: 1, -3, 7): ");
        List<Integer> positives = ListUtils.applyToList(numbers, n -> n < 0 ? -n : n);
        System.out.println("Все положительные: " + positives);

        // 3. Максимумы массивов
        List<int[]> arrays = readIntArrayList("3) Количество массивов целых чисел: ");
        List<Integer> maxValues = ListUtils.applyToList(arrays, arr -> {
            if (arr.length == 0) return 0;
            int max = arr[0];
            for (int x : arr) {
                if (x > max) max = x;
            }
            return max;
        });
        System.out.println("Максимумы массивов: " + maxValues);
    }

    // Задание 3.2
    private static void task3_2() {
        System.out.println("\nЗадание 3.2: Фильтр");

        // 1. Строки длиной >= 3
        List<String> strings = readStringList("1) Количество строк (например, 3: qwerty, asdfg, zx): ");
        List<String> filteredStrings = ListUtils.filter(strings, s -> s.length() >= 3);
        System.out.println("Строки длиной от 3 символов: " + filteredStrings);

        // 2. Убрать положительные (оставить <= 0)
        List<Integer> numbers = readIntList("2) Количество чисел (например, 3: 1, -3, 7): ");
        List<Integer> nonPositive = ListUtils.filter(numbers, n -> n <= 0);
        System.out.println("Без положительных элементов: " + nonPositive);

        // 3. Массивы без положительных элементов
        List<int[]> arrays = readIntArrayList("3) Количество массивов целых чисел: ");
        List<int[]> filteredArrays = ListUtils.filter(arrays, arr -> {
            for (int x : arr) {
                if (x > 0) return false;
            }
            return true;
        });
        System.out.print("Массивы без положительных элементов: ");
        for (int[] arr : filteredArrays) {
            System.out.print(Arrays.toString(arr) + " ");
        }
        System.out.println();
    }

    // Задание 3.3
    private static void task3_3() {
        System.out.println("\nЗадание 3.3: Сокращение");

        // 1. Склеивание строк
        List<String> strings = readStringList("1) Количество строк (например, 3: qwerty, asdfg, zx): ");
        String combined = ListUtils.reduce(strings, "", (a, b) -> a + b);
        System.out.println("Общая строка: \"" + combined + "\"");

        // 2. Сумма чисел
        List<Integer> numbers = readIntList("2) Количество чисел (например, 3: 1, -3, 7): ");
        int sum = ListUtils.reduce(numbers, 0, (a, b) -> a + b);
        System.out.println("Сумма чисел: " + sum);

        // 3. Общее количество элементов во всех списках
        int listsCount = readPositiveOrZeroInt("3) Сколько списков чисел ввести? ");
        List<List<Integer>> listOfLists = new ArrayList<>();
        for (int i = 0; i < listsCount; i++) {
            listOfLists.add(readIntList("  Сколько элементов в списке " + (i + 1) + "? "));
        }
        List<Integer> sizes = ListUtils.applyToList(listOfLists, list -> list.size());
        int totalElements = ListUtils.reduce(sizes, 0, (a, b) -> a + b);
        System.out.println("Общее количество элементов во всех списках: " + totalElements);
    }

    // Задание 3.4
    private static void task3_4() {
        System.out.println("\nЗадание 3.4: Коллекционирование");

        // 1. Разбиение на положительные и отрицательные
        List<Integer> numbers = readIntList("1) Количество чисел (например, 3: 1, -3, 7): ");
        List<List<Integer>> partitioned = ListUtils.collect(
                numbers,
                () -> {
                    List<List<Integer>> res = new ArrayList<>();
                    res.add(new ArrayList<>()); // 0 — положительные
                    res.add(new ArrayList<>()); // 1 — отрицательные
                    return res;
                },
                (res, n) -> {
                    if (n > 0) res.get(0).add(n);
                    else if (n < 0) res.get(1).add(n);
                }
        );
        System.out.println("Положительные: " + partitioned.get(0));
        System.out.println("Отрицательные: " + partitioned.get(1));

        // 2. Группировка строк по длине
        List<String> strings1 = readStringList("2) Количество строк (например, 4: qwerty, asdfg, zx, qw): ");
        Map<Integer, List<String>> byLength = ListUtils.collect(
                strings1,
                () -> new HashMap<>(),
                (map, s) -> {
                    int len = s.length();
                    if (!map.containsKey(len)) {
                        map.put(len, new ArrayList<>());
                    }
                    map.get(len).add(s);
                }
        );
        System.out.println("Группы по длине: " + byLength.values());

        // 3. Набор без дубликатов (Set)
        List<String> strings2 = readStringList("3) Количество строк (например, 4: qwerty, asdfg, qwerty, qw): ");
        Set<String> uniqueSet = ListUtils.collect(strings2, () -> new HashSet<>(), (set, s) -> set.add(s));
        System.out.println("Уникальные значения: " + uniqueSet);
    }

    // Методы проверки ввода с клавиатуры

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите число.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readPositiveOrZeroInt(String prompt) {
        while (true) {
            int n = readInt(prompt);
            if (n >= 0) {
                return n;
            }
            System.out.println("Ошибка! Количество не может быть отрицательным.");
        }
    }

    private static List<String> readStringList(String prompt) {
        int count = readPositiveOrZeroInt(prompt);
        List<String> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(readString("  Строка " + (i + 1) + ": "));
        }
        return list;
    }

    private static List<Integer> readIntList(String prompt) {
        int count = readPositiveOrZeroInt(prompt);
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(readInt("  Число " + (i + 1) + ": "));
        }
        return list;
    }

    private static List<int[]> readIntArrayList(String prompt) {
        int count = readPositiveOrZeroInt(prompt);
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int size = readPositiveOrZeroInt("  Размер массива " + (i + 1) + ": ");
            int[] arr = new int[size];
            for (int j = 0; j < size; j++) {
                arr[j] = readInt("    Элемент [" + j + "]: ");
            }
            list.add(arr);
        }
        return list;
    }
}