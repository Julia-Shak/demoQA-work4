package org.shak;

public class Main {
    public static void main(String[] args) {

        //Объявление переменной
        int num1 = 3;
        int num2 = -2;

        //1. арифметических операций
        int outcome1 = num1 + num2;
        int outcome2 = num1 - num2;
        int outcome3 = num1 * num2;
        int outcome4 = num1 / num2;
        System.out.println("Сумма: " + outcome1);
        System.out.println("Вычитание: " + outcome2);
        System.out.println("Умножение: " + outcome3);
        System.out.println("Деление: " + outcome4);
        System.out.println("Арифметические операции: " + outcome1 + outcome3 / (outcome2 * outcome4));

        //2. арифметических операций над int и double
        int a = 40;
        double b = 2.5;
        System.out.println("Арифметические операции над int и double " + (a + b));
        System.out.println("Арифметические операции над int и double " + (a - b));
        System.out.println("Арифметические операции над int и double " + a * b);
        System.out.println("Арифметические операции над int и double " + a / b);

        //3. логические операции
        int i = 120;
        int n = 45;
        if (i > n) {
          System.out.println("120 > 45");
        } else System.out.println("120 < 45");
        boolean isGreaterThan = outcome1 >= outcome3;
        System.out.println("Проверка значения логических операций = " + isGreaterThan);

        //4. переполнение при арифметической операции
        int data1 = 1001290654;
        int data2 = 1024;
        int result = (data1 * data2);
        System.out.println("С переполнением (int): " + result);
        long result2 = (long) data1 * data2;
        System.out.println("Без переполнениея (long): " + result2);
    }
}