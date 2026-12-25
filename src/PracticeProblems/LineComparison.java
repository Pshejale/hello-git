package PracticeProblems;

import java.util.Scanner;

public class LineComparison implements Comparable<LineComparison> {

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

    // UC1: Calculate length of a line
    public double calculateLength() {
        return Math.sqrt(Math.pow(x2 - x1, 2)
                + Math.pow(y2 - y1, 2));
    }

    // UC2: Check equality of two lines
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        LineComparison other = (LineComparison) obj;

        return Double.compare(this.calculateLength(),
                other.calculateLength()) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(calculateLength());
    }

    // UC3: Compare two lines
    @Override
    public int compareTo(LineComparison other) {

        return Double.compare(this.calculateLength(),
                other.calculateLength());
    }

    // Method to read line coordinates
    public static LineComparison readLine(Scanner sc) {

        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        return new LineComparison(x1, y1, x2, y2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Line Comparison Computation Program");

        System.out.println("\nEnter coordinates of Line 1:");
        LineComparison line1 = readLine(sc);

        System.out.println("\nEnter coordinates of Line 2:");
        LineComparison line2 = readLine(sc);

        System.out.println("\nLength of Line 1: "
                + line1.calculateLength());

        System.out.println("Length of Line 2: "
                + line2.calculateLength());

        // UC2: Equality check
        if (line1.equals(line2)) {
            System.out.println("Both lines are equal.");
        } else {
            System.out.println("Both lines are not equal.");
        }

        // UC3: Comparison
        int result = line1.compareTo(line2);

        if (result > 0) {
            System.out.println("Line 1 is greater than Line 2.");
        } else if (result < 0) {
            System.out.println("Line 1 is less than Line 2.");
        } else {
            System.out.println("Line 1 is equal to Line 2.");
        }

        sc.close();
    }
}