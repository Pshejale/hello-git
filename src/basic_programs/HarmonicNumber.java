package basic_programs;

import java.util.Scanner;

public class HarmonicNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of N: ");

        if (!sc.hasNextInt()) {
            System.out.println("Enter a valid integer.");
            sc.close();
            return;
        }

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("N must be greater than zero.");
            sc.close();
            return;
        }
        sc.close();
        double harmonic = 0.0;

        for (int i = 1; i <= n; i++) {
            harmonic += 1.0 / i;
        }

        System.out.println("Harmonic Number: " + harmonic);
    }
}