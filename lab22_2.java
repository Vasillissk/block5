package block5; // Убедись, что пакет совпадает с твоим

import java.util.Stack;

//практика 22.1
class RPNCalculatorModel {
    public double evaluate(String expression) {
        Stack<Double> stack = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (isNumeric(token)) {
                stack.push(Double.parseDouble(token));
            }
            else {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Недостаточно переменных для '" + token + "'");
                }
                double right = stack.pop();
                double left = stack.pop();

                switch (token) {
                    case "+": stack.push(left + right); break;
                    case "-": stack.push(left - right); break;
                    case "*": stack.push(left * right); break;
                    case "/":
                        if (right == 0) throw new ArithmeticException("Деление на ноль!");
                        stack.push(left / right);
                        break;
                    default: throw new IllegalArgumentException("Неизвестный оператор: " + token);
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Некорректное выражение (лишние числа)");
        }
        return stack.pop();
    }

    private boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

public class lab22_2 {
    public static void main(String[] args) {
        System.out.println("запуск тестов калькулятора");
        //1. Тесты на правильные выражения
        System.out.println("Тесты на правильные выражения");
        testExpression("0.2 0.3 +", 0.5);
        testExpression("2 3 * 4 5 * +", 26.0);
        testExpression("10 2 /", 5.0);
        testExpression("2 3 4 5 6 * + - /", -2.0/31.0);
        testExpression("2 3 4 5 6 * + - / -", -2.0/31.0);
        //2. Тесты на защиту от дурака (ожидаем ошибки)
        System.out.println("2. Тесты на защиту от дурака");
        testError("1 2 + *", "Недостаточно переменных");
        testError("5 0 /", "Деление на ноль");
        testError("2 3 ^", "Неизвестный оператор");
        testError("2 3 + 4", "Некорректное выражение");
        testError("2 3 + 4", "Арифметическая ошибка");
    }

    // Вспомогательный метод для проверки правильных вычислений
    private static boolean testExpression(String expression, double expected) {
        try {
            RPNCalculatorModel calc = new RPNCalculatorModel();
            double result = calc.evaluate(expression);

            // Используем Math.abs для сравнения дробных чисел (из-за погрешности)
            if (Math.abs(result - expected) < 0.0001) {
                System.out.println("Выполнено корректно '" + expression + "' = " + result);
                return true;
            } else {
                System.out.println("Ошибка! '" + expression + "' вернул " + result + ", а ожидалось " + expected);
                return false;
            }
        } catch (Exception e) {
            System.out.println("Ошибка! '" + expression + "' вызвал ошибку: " + e.getMessage());
            return false;
        }
    }

    // Вспомогательный метод для проверки ошибок
    private static void testError(String expression, String expectedErrorSubstring) {
        try {
            RPNCalculatorModel calc = new RPNCalculatorModel();
            calc.evaluate(expression);
            System.out.println("Ошибка! Выражение '" + expression + "' не вызвало ошибку!");
        } catch (Exception e) {
            if (e.getMessage().contains(expectedErrorSubstring)) {
                System.out.println("Выполнено корректно. Защита сработала: '" + expression + "' -> " + e.getMessage());
            } else {
                System.out.println("Ошибка! Не та ошибка: '" + e.getMessage() + "'");
            }
        }
    }
}