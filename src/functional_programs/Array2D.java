package functional_programs;

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;

public class Array2D {

    // Function to read integer array
    public static int[][] readIntArray(Scanner sc, int m, int n) {
        int[][] arr = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        return arr;
    }

    // Function to read double array
    public static double[][] readDoubleArray(Scanner sc, int m, int n) {
        double[][] arr = new double[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextDouble();
            }
        }

        return arr;
    }

    // Function to read boolean array
    public static boolean[][] readBooleanArray(Scanner sc, int m, int n) {
        boolean[][] arr = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextBoolean();
            }
        }

        return arr;
    }

    // Function to print integer array
    public static void printArray(int[][] arr, PrintWriter pw) {
        for (int[] row : arr) {
            for (int value : row) {
                pw.print(value + " ");
            }
            pw.println();
        }
        pw.flush();
    }

    // Function to print double array
    public static void printArray(double[][] arr, PrintWriter pw) {
        for (double[] row : arr) {
            for (double value : row) {
                pw.print(value + " ");
            }
            pw.println();
        }
        pw.flush();
    }

    // Function to print boolean array
    public static void printArray(boolean[][] arr, PrintWriter pw) {
        for (boolean[] row : arr) {
            for (boolean value : row) {
                pw.print(value + " ");
            }
            pw.println();
        }
        pw.flush();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out), true);

        System.out.print("Enter number of rows: ");
        int m = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int n = sc.nextInt();

        if (m <= 0 || n <= 0) {
            System.out.println("Rows and columns must be positive.");
            sc.close();
            return;
        }

        System.out.println("Select array type:");
        System.out.println("1. Integer");
        System.out.println("2. Double");
        System.out.println("3. Boolean");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter integer elements:");
                int[][] intArray = readIntArray(sc, m, n);

                pw.println("Integer 2D Array:");
                printArray(intArray, pw);
                break;

            case 2:
                System.out.println("Enter double elements:");
                double[][] doubleArray = readDoubleArray(sc, m, n);

                pw.println("Double 2D Array:");
                printArray(doubleArray, pw);
                break;

            case 3:
                System.out.println("Enter boolean elements:");
                boolean[][] booleanArray = readBooleanArray(sc, m, n);

                pw.println("Boolean 2D Array:");
                printArray(booleanArray, pw);
                break;

            default:
                System.out.println("Invalid choice.");
        }

        sc.close();
    }
}