package ru.mentee.power;

public class DataTypeBoundaries {
    public static void main(String[] args) {
        System.out.println(" Границы типов данных в Java:");
        System.out.println("byte: от " + Byte.MIN_VALUE + " до " + Byte.MAX_VALUE);
        System.out.println("short: от " + Short.MIN_VALUE + " до " + Short.MAX_VALUE);
        System.out.println("integer: от " + Integer.MIN_VALUE + " до " + Integer.MAX_VALUE);
        System.out.println("long: от " + Long.MIN_VALUE + " до " + Long.MAX_VALUE);
        System.out.println("float: от " + Float.MIN_VALUE + " до " + Float.MAX_VALUE);
        System.out.println("double: от " + Double.MIN_VALUE + " до " + Double.MAX_VALUE);

        System.out.println("Демонстрация переполнения:");
        System.out.println("Максимальное значение byte: " + Byte.MAX_VALUE);
        short result = (short) (Short.MAX_VALUE + 1); // если не привести тип - выдаёт ошибку

        // после прибавления значения к границе Максимального значения типа
        // начинается отсчёт по кругу, с минимального, и так с каждым типом данных
        System.out.println("После прибавления 1: " + result);
    }
}
