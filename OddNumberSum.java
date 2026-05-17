import java.util.Scanner;

public class OddNumberSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int a, b;
        int sum = 0;

        System.out.print("Enter first integer: ");
        a = input.nextInt();

        System.out.print("Enter second integer: ");
        b = input.nextInt();

        for (int i = a; i <= b; i++) {

            if (i % 2 != 0) {
                sum += i;
            }
        }

        System.out.println("Sum of odd numbers: " + sum);

        input.close();
    }
}