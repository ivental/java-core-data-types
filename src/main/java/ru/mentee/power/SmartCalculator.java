package ru.mentee.power;

public class SmartCalculator {
    public static void main(String[] args) {

        int a = 97;
        int b = 20;
        int f = 7;
        int h = 3;
        int zeroInt = 0;
        double c = 7.7;
        double d = 3.2;
        double zeroDouble = 0.0;
        int sumInt = a + b;
        double subDouble = c - d;
        double multDouble = a * c;
        double divDouble = (double) b / f;
        int divInt1 = b / f;
        int divInt2 = b % f;
        double mathDouble = Math.pow(h,f);
        double dResult = c / zeroDouble;

        System.out.println("Умный калькулятор: ");
        System.out.println();
        System.out.println("Сложение: " + a + " + " + b + " = " + sumInt + " (тип: int)");
        System.out.println("Вычитание: " + c + " - " + d + " = " + subDouble + " (тип: double)");
        System.out.println("Умножение: " + a + " * " + c + " = " + multDouble + " (тип: double)");
        System.out.println("Деление: " + b + " / " + f + " = " + divDouble + " (тип: double)");
        System.out.println("Деление целочисленное: " + b + " / " + f + " = " + divInt1 + " (тип: int)");
        System.out.println("Остаток от деления: " + b + " % " + f + " = " + divInt2 + " (тип: int)");
        System.out.println("Возведение в степень: " + h + "^" + f + " = " +  mathDouble + " (тип: double)");
        System.out.println();
        System.out.println("-- ОБРАБОТКА ОСОБЫХ СЛУЧАЕВ --");
        System.out.println("Деление на ноль (для double): " + c + " / " + zeroDouble + " = " + dResult);
        System.out.println("Деление на ноль (для int): ");

        // Деление на ноль для int
        try {
            int zeroResult = a / zeroInt;
            System.out.println("Деление на ноль (для int): " + a + " / " + zeroInt + " = " + zeroResult);
        } catch (ArithmeticException e){
            System.out.println("Попытка деления на ноль (для int): Exception in thread \"main\" " +
                    "java.lang.ArithmeticException: " + e.getMessage());
        }
    }
}



