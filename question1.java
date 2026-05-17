import java.util.Scanner;

public class ShoppingCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Arrays to store item names and prices
        String[] items = new String[3];
        double[] prices = new double[3];

        double total = 0;

        // Input using for loop
        for (int i = 0; i < 3; i++) {

            System.out.print("Enter item " + (i + 1) + ": ");
            items[i] = input.nextLine();

            System.out.print("Enter price " + (i + 1) + ": ");
            prices[i] = input.nextDouble();
            input.nextLine();

            total += prices[i];
        }

        // Calculate average
        double average = total / 3;

        // Display output
        System.out.println("\nItems entered:");

        for (int i = 0; i < 3; i++) {
            System.out.println(items[i] + " - " + prices[i]);
        }

        System.out.println("\nTotal price: " + total);
        System.out.printf("Average price: %.2f%n", average);

        input.close();
    }
}