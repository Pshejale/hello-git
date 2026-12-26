package LogicalProblems;

import java.util.Scanner;

public class ReverseNumber {

    // Reverse the digits of the given number
    public static long reverseNumber(int number) {

        long reverse = 0;

        while (number != 0) {

            // Extract the last digit
            int remainder = number % 10;

            // Append the digit to the reversed number
            reverse = reverse * 10 + remainder;

            // Remove the last digit
            number = number / 10;
        }

        return reverse;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        long reversedNumber = reverseNumber(number);

        System.out.println("Original Number: " + number);
        System.out.println("Reversed Number: " + reversedNumber);

        sc.close();
    }
}