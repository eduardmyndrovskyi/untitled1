package app;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1
        System.out.print("1. Введіть ціле число: ");
        int number = scanner.nextInt();
        printSquare(number);

        System.out.println();

        // 2
        double radius = 3.5;
        double height = 10.0;
        double volume = calculateCylinderVolume(radius, height);
        System.out.println("2. Об'єм циліндра з радіусом " + radius +
                " і висотою " + height + " дорівнює " + volume + ".");

        System.out.println();

        // 3
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = sumArray(numbers);
        System.out.println("3. Масив чисел: " + Arrays.toString(numbers));
        System.out.println("Сума всіх елементів масиву дорівнює " + sum + ".");

        System.out.println();

        // clearing the buffer after nextInt()
        scanner.nextLine();

        // 4
        System.out.print("4. Введіть рядок: ");
        String text = scanner.nextLine();
        String reversedText = reverseString(text);
        System.out.println("Рядок в зворотньому порядку: " + reversedText);

        System.out.println();

        // 5
        System.out.print("5. Введіть a: ");
        int a = scanner.nextInt();
        System.out.print("Введіть b: ");
        int b = scanner.nextInt();
        int powerResult = power(a, b);
        System.out.println("Результат " + a + "^" + b + " дорівнює " + powerResult + ".");

        System.out.println();

        // clearing the buffer after nextInt()
        scanner.nextLine();

        // 6
        System.out.print("6. Введіть ціле число n: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Введіть текстовий рядок: ");
        String repeatText = scanner.nextLine();
        printTextNTimes(n, repeatText);

        scanner.close();
    }

    // 1
    public static void printSquare(int number) {
        int square = number * number;
        System.out.println("Квадрат числа " + number + " дорівнює " + square + ".");
    }

    // 2
    public static double calculateCylinderVolume(double radius, double height) {
        return Math.PI * radius * radius * height;
    }

    // 3
    public static int sumArray(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }

    // 4
    public static String reverseString(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return reversed;
    }

    // 5
    public static int power(int a, int b) {
        int result = 1;
        for (int i = 1; i <= b; i++) {
            result *= a;
        }
        return result;
    }

    // 6
    public static void printTextNTimes(int n, String text) {
        for (int i = 0; i < n; i++) {
            System.out.println(text);
        }
    }
}