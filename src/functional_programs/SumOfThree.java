package functional_programs;

import java.util.Scanner;

public class SumOfThree {

    public static void findTriplets(int[] arr) {

        int count = 0;
        int n = arr.length;

        System.out.println("Triplets with sum ZERO:");

        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {

                    if ((long) arr[i] + arr[j] + arr[k] == 0) {

                        System.out.println(arr[i] + " " + arr[j] + " " + arr[k]);
                        count++;
                    }
                }
            }
        }

        System.out.println("Total number of triplets: " + count);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of integers: ");
        int n = sc.nextInt();

        if (n < 3) {
            System.out.println("Enter at least 3 integers.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter " + n + " integers:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        findTriplets(arr);

        sc.close();
    }
}