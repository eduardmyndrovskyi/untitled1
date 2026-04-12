package app;

public class Main {

    public static void main(String[] args) {

        double income = 18000.00;
        double taxRate;
        double taxAmount;

        if (income >= 0 && income <= 10000) {
            taxRate = 2.5;
        } else if (income > 10000 && income <= 25000) {
            taxRate = 4.3;
        } else {
            taxRate = 6.7;
        }

        taxAmount = income * taxRate / 100;

        System.out.printf("Income is EUR %.2f%n", income);
        System.out.printf("Tax rate is %.1f%%%n", taxRate);
        System.out.printf("Tax amount is EUR %.2f%n", taxAmount);
    }
}