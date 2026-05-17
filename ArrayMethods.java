import java.util.Scanner;

public class ArrayMethods {

    // Method 1: count even numbers
    public static int countEven(int[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    // Method 2: find largest number
    public static int findLargest(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    // Method 3: print array in reverse
    public static void reversePrint(int[] arr) {
        System.out.print("Array in reverse: ");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] arr = new int[10];

        // Input values
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }

        // Output results
        System.out.println("\nNumber of even values: " + countEven(arr));
        System.out.println("Largest value: " + findLargest(arr));
        reversePrint(arr);

        input.close();
    }
}