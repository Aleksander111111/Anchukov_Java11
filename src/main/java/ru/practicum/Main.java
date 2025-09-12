package ru.practicum;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Задача 1: Работа с двумя целыми числами
        System.out.println("Задача 1: Введите два целых числа (a и b):");
        System.out.print("a = ");
        int a = scanner.nextInt();
        System.out.print("b = ");
        int b = scanner.nextInt();

        // Сравнение чисел
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        // Арифметические операции
        System.out.println("Сложение: " + (a + b));
        System.out.println("Вычитание: " + (a - b));

        // Проверка деления на ноль
        if (b != 0) {
            System.out.println("Деление: " + ((double) a / b));
        } else {
            System.out.println("Деление невозможно: делитель равен нулю");
        }

        System.out.println("Умножение: " + (a * b));

        // Задача 2: Сравнение двух строк
        System.out.println("\nЗадача 2: Введите две строки:");
        scanner.nextLine(); // Очистка буфера
        System.out.print("Строка a: ");
        String strA = scanner.nextLine();
        System.out.print("Строка b: ");
        String strB = scanner.nextLine();

        if (strA.equals(strB)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        // Задача 3: Вывод всех чётных чисел из массива
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("\nЗадача 3: Чётные числа из массива:");
        for (int num : array) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println(); // Перенос строки после вывода чисел

        scanner.close();
    }
}