package app;

import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        int[] numbers = new int[20];
        Random random = new Random();

        // filling the array with random numbers from -100 to 100
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(201) - 100;
        }

        System.out.println("Elements of array: " + Arrays.toString(numbers));

        int negativeSum = 0;
        int evenCount = 0;
        int oddCount = 0;

        int min = numbers[0];
        int max = numbers[0];
        int minIndex = 0;
        int maxIndex = 0;

        int firstNegativeIndex = -1;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] < 0) {
                negativeSum += numbers[i];

                if (firstNegativeIndex == -1) {
                    firstNegativeIndex = i;
                }
            }

            if (numbers[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }

            if (numbers[i] < min) {
                min = numbers[i];
                minIndex = i;
            }

            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        System.out.println("Sum of negative numbers: " + negativeSum);
        System.out.println("Count of even numbers: " + evenCount);
        System.out.println("Count of odd numbers: " + oddCount);
        System.out.println("Minimum element: " + min + " (index " + minIndex + ")");
        System.out.println("Maximum element: " + max + " (index " + maxIndex + ")");

        if (firstNegativeIndex == -1 || firstNegativeIndex == numbers.length - 1) {
            System.out.println("There are no numbers after the first negative number, or no negative numbers at all.");
        } else {
            int sumAfterFirstNegative = 0;
            int countAfterFirstNegative = 0;

            for (int i = firstNegativeIndex + 1; i < numbers.length; i++) {
                sumAfterFirstNegative += numbers[i];
                countAfterFirstNegative++;
            }

            double average = (double) sumAfterFirstNegative / countAfterFirstNegative;
            System.out.printf("Average of numbers after first negative number: %.2f%n", average);
        }
    }
}