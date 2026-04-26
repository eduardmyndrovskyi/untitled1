package app;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int[] numbers = new int[15];
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // filling an Array with random numbers from 1 to 100
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100) + 1;
        }

        System.out.println("Initial array: " + Arrays.toString(numbers));

        // insertion Sort
        for (int i = 1; i < numbers.length; i++) {
            int key = numbers[i];
            int j = i - 1;

            while (j >= 0 && numbers[j] > key) {
                numbers[j + 1] = numbers[j];
                j--;
            }

            numbers[j + 1] = key;
        }

        System.out.println("Sorted array: " + Arrays.toString(numbers));

        System.out.print("Enter a number to search: ");
        int target = scanner.nextInt();

        // binary Search
        int left = 0;
        int right = numbers.length - 1;
        int index = -1;

        while (left <= right) {
            int middle = (left + right) / 2;

            if (numbers[middle] == target) {
                index = middle;
                break;
            } else if (numbers[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        if (index != -1) {
            System.out.println("Index of number " + target + " in sorted array: " + index);
        } else {
            System.out.println("Number " + target + " is not in the array.");
        }

        scanner.close();
    }
}