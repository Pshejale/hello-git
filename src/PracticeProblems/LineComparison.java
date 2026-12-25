package PracticeProblems;

import java.util.Scanner;

public class LineComparison {

    private final double x1;
    private final double y1;
    private final double x2;
    private final double y2;

    // Constructor
    public LineComparison(double x1, double y1,
                          double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    // Method to calculate line length
    public double calculateLength() {
        return Math.sqrt(Math.pow(x2 - x1, 2)
                + Math.pow(y2 - y1, 2));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Line Comparison Computation Program");

        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        LineComparison line = new LineComparison(x1, y1, x2, y2);

        System.out.println("Length of the line: "
                + line.calculateLength());

        sc.close();
    }
}