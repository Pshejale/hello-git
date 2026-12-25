package functional_programs;

import java.util.Scanner;

public class Quadratic {

    public static void findRoots(double a, double b, double c) {

        if (a == 0) {
            System.out.println("Not a quadratic equation.");
            return;
        }

        double delta = b * b - 4 * a * c;

        System.out.println("Delta: " + delta);

        if (delta > 0) {

            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2 * a);

            System.out.println("Two distinct real roots:");
            System.out.println("Root 1: " + root1);
            System.out.println("Root 2: " + root2);

        } else if (delta == 0) {

            double root = -b / (2 * a);

            System.out.println("Two equal real roots:");
            System.out.println("Root 1: " + root);
            System.out.println("Root 2: " + root);

        } else {

            double real = -b / (2 * a);
            double imaginary = Math.sqrt(-delta) / Math.abs(2 * a);

            System.out.println("Two complex roots:");
            System.out.println("Root 1: " + real + " + " + imaginary + "i");
            System.out.println("Root 2: " + real + " - " + imaginary + "i");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter the value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter the value of c: ");
        double c = sc.nextDouble();

        findRoots(a, b, c);

        sc.close();
    }
}