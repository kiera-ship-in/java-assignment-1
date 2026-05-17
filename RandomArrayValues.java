import java.util.Random;

public class RandomArrayValues {

    public static void main(String[] args) {

        int[] values = new int[10];

        Random rand = new Random();

        int max = 0;
        int min = 101;

        // Fill array with random numbers
        for (int i = 0; i < values.length; i++) {
            values[i] = rand.nextInt(100) + 1;
        }

        // Display values
        System.out.println("Array values:");
        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i] + " ");
        }

        // Find max and min
        for (int i = 0; i < values.length; i++) {

            if (values[i] > max) {
                max = values[i];
            }

            if (values[i] < min) {
                min = values[i];
            }
        }

        System.out.println("\n\nLargest value: " + max);
        System.out.println("Smallest value: " + min);
    }
}