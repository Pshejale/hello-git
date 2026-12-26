package LogicalProblems;

import java.util.Scanner;

public class FibonacciSeries {

    // Generate Fibonacci series
    public static void generateFibonacci(int n) {

        long first = 0;
        long second = 1;

        System.out.println("Fibonacci Series:");

        for (int i = 0; i < n; i++) {

            System.out.print(first + " ");

            if (i < n - 1) {
                long next = first + second;
                first = second;
                second = next;
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        // Validate the number of terms
        if (n <= 0 || n > 92) {
            System.out.println("Enter a number between 1 and 92.");
        } else {
            generateFibonacci(n);
        }

        sc.close();
    }
}