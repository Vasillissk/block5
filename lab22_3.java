package block5;

public class lab22_3 {
    public static void main(String[] args) {
        RPNCalculatorModel calc = new RPNCalculatorModel();
        int passed = 0, failed = 0;

        // Тест 1: Простое сложение
        if (calc.evaluate("2 3 +") == 5.0) passed++;
        else failed++;

        // Тест 2: Умножение и сложение
        if (calc.evaluate("2 3 * 4 5 * +") == 26.0) passed++;
        else failed++;

        // Тест 3: Деление
        if (calc.evaluate("10 2 /") == 5.0) passed++;
        else failed++;

        System.out.println("Пройдено тестов: " + passed);
        System.out.println("Провалено тестов: " + failed);

        // Тест на защиту (исключение)
        try {
            calc.evaluate("1 2 + *"); // Не хватает чисел
            System.out.println("Тест на ошибку НЕ пройден!");
        } catch (IllegalArgumentException e) {
            System.out.println("Тест на ошибку пройден! Поймано: " + e.getMessage());
        }
    }
}
