package LogicalProblems;

import java.util.Scanner;
import java.util.Random;
import java.util.HashSet;

public class CouponNumbers {

    private static final Random random = new Random();

    // Generate a random coupon number
    public static int generateCoupon(int n) {

        return random.nextInt(n) + 1;
    }

    // Collect all distinct coupon numbers
    public static long collectCoupons(int n) {

        HashSet<Integer> coupons = new HashSet<>();

        long totalRandomNumbers = 0;

        while (coupons.size() < n) {

            int coupon = generateCoupon(n);

            totalRandomNumbers++;

            System.out.println("Generated Coupon: " + coupon);

            // Check whether the coupon is new
            if (coupons.add(coupon)) {

                System.out.println("New Coupon Collected");
            } else {

                System.out.println("Duplicate Coupon");
            }
        }

        System.out.println("\nDistinct Coupons: " + coupons);

        return totalRandomNumbers;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of distinct coupons: ");
        int n = sc.nextInt();

        if (n <= 0) {

            System.out.println("Enter a positive number.");

        } else {

            long totalRandomNumbers = collectCoupons(n);

            System.out.println("Total Random Numbers Generated: "
                    + totalRandomNumbers);
        }

        sc.close();
    }
}