package LogicalProblems;

import java.util.Scanner;

public class Stopwatch {

    // Start the stopwatch
    public static long startStopwatch() {

        return System.nanoTime();
    }

    // Stop the stopwatch
    public static long stopStopwatch() {

        return System.nanoTime();
    }

    // Calculate elapsed time in seconds
    public static double calculateElapsedTime(long startTime,
                                              long stopTime) {

        return (stopTime - startTime) / 1_000_000_000.0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Stopwatch Program");

        System.out.println("Press Enter to start the stopwatch");
        sc.nextLine();

        long startTime = startStopwatch();

        System.out.println("Stopwatch Started");

        System.out.println("Press Enter to stop the stopwatch");
        sc.nextLine();

        long stopTime = stopStopwatch();

        System.out.println("Stopwatch Stopped");

        double elapsedTime =
                calculateElapsedTime(startTime, stopTime);

        System.out.printf("Elapsed Time: %.3f seconds%n",
                elapsedTime);

        System.out.printf("Elapsed Time: %.3f milliseconds%n",
                elapsedTime * 1000);

        sc.close();
    }
}
