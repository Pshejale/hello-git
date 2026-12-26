package LogicalProblems;

import java.util.Scanner;

public class PerfectNumber {

    // Check whether the given number is perfect
    public static boolean isPerfectNumber(int number) {

        if (number <= 1) {
            return false;
        }

        long sum = 0;

        // Find all positive divisors excluding the number
        for (int i = 1; i <= number / 2; i++) {

            if (number % i == 0) {
                sum += i;
            }
        }

        // Compare the sum of divisors with the number
        return sum == number;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (isPerfectNumber(number)) {
            System.out.println(number + " is a Perfect Number");
        } else {
            System.out.println(number + " is not a Perfect Number");
        }

        sc.close();
    }
}