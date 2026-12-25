package basic_programs;

import java.awt.event.AdjustmentEvent;
import java.util.Scanner;

public class QuotientReminder {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the dividend:");
        int dividend = sc.nextInt();

        System.out.print("Enter  the devisior:");
        int divisior = sc.nextInt();

        sc.close();

        if(divisior==0){
            System.out.println("Divisior can not be zero.");
            return;
        }
        else {
            int quotient = dividend / divisior;
            int reminder = dividend % divisior;

            System.out.println("Quotient:"+quotient);
            System.out.println("Reminder:"+reminder);
        }
    }
}
