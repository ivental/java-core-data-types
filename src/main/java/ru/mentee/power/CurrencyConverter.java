package ru.mentee.power;

public class CurrencyConverter {
    public static void main(String[] args) {
        // Константы курсов валют
        final float USD_RATE = 81.9F;
        final float EUR_RATE = 96.05F;
        final float CNY_RATE = 11.42F;

        // Конвертация разных видов валют
        float usdRub100 = USD_RATE * 100;
        float rubUsd100 = 100 / USD_RATE;
        float eurRub50 = EUR_RATE * 50;
        float rubEur1000 = 1000 / EUR_RATE;
        float cnyRub350 = CNY_RATE * 350;

        // Вывод результатов в консоль
        System.out.println(" Курсы валют:");
        System.out.println("1 USD = " + USD_RATE + " RUB ");
        System.out.println("1 EUR = " + EUR_RATE + " RUB ");
        System.out.println("1 CNY = " + CNY_RATE + " RUB ");
        System.out.println(" Конвертация:");
        System.out.println("100 USD = " + usdRub100 + " RUB ");
        System.out.println("100 RUB = " + rubUsd100 + " USD ");
        System.out.println("50 EUR = " + eurRub50 + " RUB ");
        System.out.println("1000 RUB = " + rubEur1000 + " EUR ");
        System.out.println("350 CNY = " + cnyRub350 + " RUB ");

        //Демонстрация проблемы точности с double
        double result = 0.1 + 0.2;
        boolean isEqual = (result == 0.3);
        System.out.println("Демонстрация проблемы точности с double:");
        System.out.println(result);
        System.out.println("(0.1 + 0.2) == 0.3 is: " + isEqual);

    }
}
