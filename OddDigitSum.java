import java.util.Scanner;

public class OddDigitSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int digit;
        int sum = 0;

        System.out.print("Enter a number: ");
        number = input.nextInt();

        while (number > 0) {

            digit = number % 10;

            if (digit % 2 != 0) {
                sum += digit;
            }

            number = number / 10;
        }

        System.out.println("Sum of odd digits: " + sum);

        input.close();
    }
}