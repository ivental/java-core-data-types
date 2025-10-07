package ru.mentee.power;

public class TypePuzzle {
    public static void main(String[] args) {
        // Переполнение
        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;
        System.out.println(" -- Переполнение --");
        System.out.println("Максимальное значение int: " + max);
        System.out.println("Минимальное значение int: " + min);
        // При переполнении значение перескакивает на противоположный конец диапазона.
        System.out.println("Если к максимальному значению прибавить 1, получим " + (max + 1));
        System.out.println("Если от минимального значения отнять 1, получим " + (min - 1));
        // Использовать методы с проверкой переполнения
        try {
            int result = Math.addExact(max, 1); // Выбросит ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Поймана ошибка " + e.getMessage());
            System.out.println("Использовать Math.addExact для безопасного сложения");
        }
        System.out.println();


        //Сравнение чисел с плавающей точкой
        double a = 0.1;
        double b = 0.2;
        double sum = a + b;
        double target = 0.3;

        //Числа с плавающей точкой хранятся в двоичном виде, и некоторые десятичные дроби (как 0.1)
        // не могут быть точно представлены.
        System.out.println(" -- Сравнение чисел с плавающей точкой --");
        System.out.println("При сравнении (0.1 + 0.2) c 0.3, выдаст " + (sum == target));
        System.out.println("Потому что " + a + " + " + b + " = " + sum);

        double epsilon = 0.000001;
        System.out.println("Решение: Использовать epsilon для сравнения: " + (Math.abs((0.1 + 0.2) - 0.3) < epsilon));
        System.out.println();
        // Конкатенация строк
        //
        String str = "Результат: " + 1 + 2;
        String result = "Результат: " + (1 + 2);
        // Операция сложения (+) выполняется слева направо, и когда один из операндов - строка,
        // происходит конкатенация (объединение строк).
        System.out.println(" -- Конкатенация строк --");
        System.out.println("Если при создании строки ввести \"Результат:\" + 1 + 2, то получим: " + str);
        System.out.println("Для правильного сложения нужно записывать так - \"Результат:\" + (1 + 2), получим: "
                + result);
    }
}
