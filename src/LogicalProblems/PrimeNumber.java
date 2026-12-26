package LogicalProblems;

import java.util.Scanner;

public class PrimeNumber {

    // Check whether the given number is prime
    public static boolean isPrime(int number) {

        // Numbers less than 2 are not prime
        if (number <= 1) {
            return false;
        }

        // Check divisibility up to the square root
        for (int i = 2; i <= number / i; i++) {

            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (isPrime(number)) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }

        sc.close();
    }
}