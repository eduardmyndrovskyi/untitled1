package app;

import java.text.Format;

public class Main  {
    public static void main(String[] args) {

//        product no 1
        String productName1 = "smartphone";
        int quantity1 = 59;
        double price1 = 205.99;
        int days1 = 5;

        double totalSales1 = quantity1 * price1;
        double salesPerDay1 = totalSales1 / days1;

//        product no 2
        String productName2 = "laptop";
        int quantity2 = 55;
        double price2 = 190.67;
        int days2 = 7;

        double totalSales2 = quantity2 * price2;
        double salesPerDay2 = totalSales2 / days2;

//        output
        System.out.printf("Product No 1: %s,%n", productName1);
        System.out.printf("total sales for %d days is EUR %s,%n", days1, formatMoney(totalSales1));
        System.out.printf("sales by day is EUR %s,%n", formatMoney(salesPerDay1));

        System.out.println();

        System.out.printf("Product No 2: %s,%n", productName2);
        System.out.printf("total sales for %d days is EUR %s,%n", days2, formatMoney(totalSales2));
        System.out.printf("sales by day is EUR %s.%n", formatMoney(salesPerDay2));
    }

    public static String formatMoney(double value) {
        return String.format("%.2f", value).replace('.', ',');
    }
}


