import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Рекурсия из мастерской:");
        System.out.println("Сумма от 1 до 5: " + RecursionTasks.sumTo(5));
        System.out.println("2 в степени 10: " + RecursionTasks.power(2, 10));
        System.out.println("Разворот слова Java: " + RecursionTasks.reverseString("Java"));
        System.out.println("fib(10): " + RecursionTasks.fibonacci(10));

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите числа для задания 13 (ноль завершает ввод):");
        RecursionTasks.printNumbersOnOddPositions(scanner, 1);
        scanner.nextLine();

        int number = 1304;
        System.out.print("Цифры числа " + number + " слева направо: ");
        RecursionTasks.printDigitsForward(number, RecursionTasks.highestPlace(number));
        System.out.println();
        System.out.print("Цифры справа налево: ");
        RecursionTasks.printDigitsBackward(number);
        System.out.println();

        ExceptionExamples.runDemos(scanner);
    }
}

class RecursionTasks {
    static int sumTo(int n) {
        if (n <= 0) return 0;
        return n + sumTo(n - 1);
    }

    static long power(long base, int exponent) {
        if (exponent < 0) throw new IllegalArgumentException("Степень должна быть неотрицательной");
        if (exponent == 0) return 1;
        return base * power(base, exponent - 1);
    }

    static String reverseString(String text) {
        if (text.isEmpty()) return text;
        return reverseString(text.substring(1)) + text.charAt(0);
    }

    static long fibonacci(int n) {
        return fibonacci(n, new long[n + 1], new boolean[n + 1]);
    }

    private static long fibonacci(int n, long[] values, boolean[] calculated) {
        if (n <= 1) return n;
        if (calculated[n]) return values[n];
        values[n] = fibonacci(n - 1, values, calculated) + fibonacci(n - 2, values, calculated);
        calculated[n] = true;
        return values[n];
    }

    static void printNumbersOnOddPositions(Scanner input, int position) {
        if (!input.hasNextInt()) return;
        int number = input.nextInt();
        if (number == 0) return;
        if (position % 2 == 1) System.out.print(number + " ");
        printNumbersOnOddPositions(input, position + 1);
    }

    static int highestPlace(int number) {
        if (number < 10) return 1;
        return 10 * highestPlace(number / 10);
    }

    static void printDigitsForward(int number, int place) {
        if (place == 0) return;
        System.out.print(number / place + " ");
        printDigitsForward(number % place, place / 10);
    }

    static void printDigitsBackward(int number) {
        System.out.print(number % 10 + " ");
        if (number >= 10) printDigitsBackward(number / 10);
    }
}

class ExceptionExamples {
    static void runDemos(Scanner scanner) {
        System.out.println("\nОбработка исключений:");
        try {
            int zero = 0;
            System.out.println(2 / zero);
        } catch (ArithmeticException exception) {
            System.out.println("Задание 1: деление на ноль поймано");
        } finally {
            System.out.println("Задание 4: блок finally сработал");
        }

        try {
            int value = Integer.parseInt("Qwerty");
            System.out.println(2 / value);
        } catch (NumberFormatException exception) {
            System.out.println("Задание 2: строка не является целым числом");
        } catch (ArithmeticException exception) {
            System.out.println("Задание 2: деление на ноль");
        } catch (Exception exception) {
            System.out.println("Задание 3: другая ошибка: " + exception.getMessage());
        }

        ThrowsDemo demo = new ThrowsDemo();
        demo.printMessage(null);
        try {
            demo.printDetails("");
        } catch (RuntimeException exception) {
            System.out.println("Задание 7: исключение дошло до вызывающего метода");
        }
        System.out.println("Задание 8: введите ключ (пустой ключ даст еще одну попытку):");
        demo.getKey(scanner);

        try {
            checkAge(17);
        } catch (InvalidAgeException exception) {
            System.out.println("Свое исключение: " + exception.getMessage());
        }
    }

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Возраст должен быть не меньше 18");
    }

    static int divide(int first, int second) {
        return first / second;
    }
}

class ThrowsDemo {
    void printMessage(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (NullPointerException exception) {
            System.out.println("Задание 6: ключ равен null, обработали исключение");
        } catch (Exception exception) {
            System.out.println("Задание 6: " + exception.getMessage());
        }
    }

    void printDetails(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (Exception exception) {
            throw new RuntimeException("Задание 7: ошибка передана выше", exception);
        }
    }

    void getKey(Scanner scanner) {
        for (int attempt = 1; attempt <= 2; attempt++) {
            String key = scanner.nextLine();
            try {
                System.out.println(getDetails(key));
                return;
            } catch (Exception exception) {
                System.out.println("Ключ не может быть пустым.");
            }
        }
        System.out.println("Попытки закончились.");
    }

    private String getDetails(String key) throws Exception {
        if (key == null) throw new NullPointerException("null key");
        if (key.isEmpty()) throw new Exception("Key set to empty string");
        return "Данные для ключа " + key;
    }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) { super(message); }
}
