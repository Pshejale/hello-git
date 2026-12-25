package basic_programs;

import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");

        if (!sc.hasNextInt()) {
            System.out.println("Enter a valid integer.");
            sc.close();
            return;
        }

        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("Enter a number greater than 1.");
            sc.close();
            return;
        }

        System.out.print("Prime factors of " + n + " are: ");

        for (int i = 2; (long) i * i <= n; i++) {

            while (n % i == 0) {
                System.out.print(i + " ");
                n = n / i;
            }
        }

        if (n > 1) {
            System.out.print(n);
        }
        System.out.println();
        sc.close();
    }
}