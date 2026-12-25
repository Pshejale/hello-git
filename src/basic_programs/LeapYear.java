package basic_programs;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a four-digit year: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            sc.close();
            return;
        }

        int year = sc.nextInt();
        sc.close();
        if (year < 1000 || year > 9999) {
            System.out.println("Enter a valid four-digit year.");
        } else {
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {

                System.out.println(year + " is a Leap Year.");
            } else {
                System.out.println(year + " is not a Leap Year.");
            }
        }
    }
}
