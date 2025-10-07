package ru.mentee.power;

public class DataTypesInAction {
    public static void main(String[] args) {
        //     1. Целочисленное деление:
        int a = 120;
        int b = 65;
        int c = 150;
        int d = 35;
        int result1 = a / b;
        int result2 = c / d;
        // При целочисленном делении округление происходит в меньшую сторону.
        System.out.println("1. Целочисленное деление:");
        System.out.println("120 / 65 = " + result1 + " (дробная часть отбрасывается)");
        System.out.println("150 / 35 = " + result2 + " (дробная часть отбрасывается)");
        System.out.println();


        //      2. Деление с плавающей точкой:
        int e = 11;
        float f = 4.5f;
        float resultF = e / f;
        // В таком случае в итоге получается данные с плавающей точкой.
        System.out.println("2. Деление с плавающей точкой: ");
        System.out.println("11 / 4.5 = " + resultF + " (результат с плавающей точкой)");
        System.out.println();

        // 3. Явное приведение типов:
        double g = 6.75;
        int g1 = (int) g;
        int h = 80;
        char h1 = (char) h;
        long l = 1000000000000L;
        int l1 = (int) l;
        System.out.println("3. Явное приведение типов:");
        System.out.println("double 6.75 к int: " + g1 + " (дробная часть отбрасывается)");
        System.out.println("int 80 к char: " + h1 + " (символ с кодом 80)");
        System.out.println("long 1000000000000 к int: " + l1 + " (переполнение)");
        System.out.println();

        //           4. Автоматическое повышение типа:
        byte b1 = 10;
        byte b2 = 20;
        int b3 = b1 + b2;
        int i1 = 50;
        double d1 = 2.5;
        double d2 = i1 / d1;
        System.out.println("4. Автоматическое повышение типа:");
        System.out.println("byte + byte = int: 10 + 20 = " + b3 + " (тип результата int)");
        System.out.println("int / double = double: 50 / 2.5 = " + d2 + " (тип результата double)");
        System.out.println();

        //           5. Операции с boolean:
        boolean bool1 = true;
        boolean bool2 = false;

        System.out.println("5. Операции с boolean значениями:");
        System.out.println("true && false = " + (bool1 && bool2));
        System.out.println("true || false = " + (bool1 || bool2));
        System.out.println("!true = " + (!bool1));
        System.out.println("true == false = " + (bool1 == bool2));
        System.out.println();

        //           6. Работа с символами:
        char ch1 = 'A';
        int code1 = (int) ch1;
        int int1 = 66;
        char code2 = (char) int1;
        char result = (char) (ch1 + 1);
        boolean isEqualChar = int1 == result;
        System.out.println("6. Работа с символами: ");
        System.out.println("Символ 'A' имеет код: " + code1);
        System.out.println("Символ с кодом 66: " + code2);
        System.out.println("'A' + 1 = " + result + " (символ сдвигается на 1 позицию в таблице Unicode)");
        System.out.println("Если сравнить код 66 и операцию (char 'A' + 1),то получим: " + isEqualChar);

    }
}
