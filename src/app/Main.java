package app;

import java.util.Random;

public class Main {

    public static void main(String[] args) {

        int[][] matrix = new int[4][4];
        Random random = new Random();

        // заповнення матриці випадковими числами від 1 до 50
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = random.nextInt(50) + 1;
            }
        }

        // виведення матриці
        System.out.println("Матриця 4x4:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        int evenRowsSum = 0;
        int oddRowsSum = 0;
        long evenColumnsProduct = 1;
        long oddColumnsProduct = 1;

        // сума елементів у парних і непарних рядках
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (i % 2 == 0) {
                    evenRowsSum += matrix[i][j];
                } else {
                    oddRowsSum += matrix[i][j];
                }
            }
        }

        // добуток елементів у парних і непарних стовпцях
        for (int j = 0; j < matrix[0].length; j++) {
            for (int i = 0; i < matrix.length; i++) {
                if (j % 2 == 0) {
                    evenColumnsProduct *= matrix[i][j];
                } else {
                    oddColumnsProduct *= matrix[i][j];
                }
            }
        }

        System.out.println();
        System.out.println("Сума елементів у парних рядках (рядок 0, 2): " + evenRowsSum);
        System.out.println("Сума елементів у непарних рядках (рядок 1, 3): " + oddRowsSum);
        System.out.println("Добуток елементів у парних стовпцях (стовпець 0, 2): " + evenColumnsProduct);
        System.out.println("Добуток елементів у непарних стовпцях (стовпець 1, 3): " + oddColumnsProduct);

        // перевірка на магічний квадрат
        boolean isMagicSquare = true;

        int magicSum = 0;
        for (int j = 0; j < matrix[0].length; j++) {
            magicSum += matrix[0][j];
        }

        // перевірка сум рядків
        for (int i = 0; i < matrix.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                rowSum += matrix[i][j];
            }
            if (rowSum != magicSum) {
                isMagicSquare = false;
                break;
            }
        }

        // перевірка сум стовпців
        if (isMagicSquare) {
            for (int j = 0; j < matrix[0].length; j++) {
                int columnSum = 0;
                for (int i = 0; i < matrix.length; i++) {
                    columnSum += matrix[i][j];
                }
                if (columnSum != magicSum) {
                    isMagicSquare = false;
                    break;
                }
            }
        }

        // перевірка головної діагоналі
        if (isMagicSquare) {
            int mainDiagonalSum = 0;
            for (int i = 0; i < matrix.length; i++) {
                mainDiagonalSum += matrix[i][i];
            }
            if (mainDiagonalSum != magicSum) {
                isMagicSquare = false;
            }
        }

        // перевірка побічної діагоналі
        if (isMagicSquare) {
            int secondaryDiagonalSum = 0;
            for (int i = 0; i < matrix.length; i++) {
                secondaryDiagonalSum += matrix[i][matrix.length - 1 - i];
            }
            if (secondaryDiagonalSum != magicSum) {
                isMagicSquare = false;
            }
        }

        System.out.println();
        if (isMagicSquare) {
            System.out.println("Матриця є магічним квадратом");
        } else {
            System.out.println("Матриця не є магічним квадратом");
        }
    }
}