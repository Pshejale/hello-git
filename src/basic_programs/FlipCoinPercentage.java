package basic_programs;

import java.util.Scanner;

public class FlipCoinPercentage {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of coin flips:");

        if(!sc.hasNextInt()){
            System.out.println("Enter positive Integer.");
            sc.close();
            return;
        }
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Number must be positive.");
            sc.close();
            return;
        }
        int heads=0;
        int tails=0;

        for(int i=0;i<n;i++){
            double random=Math.random();

            if(random<0.5){
                tails++;
            }
            else {
                heads++;
            }
        }

        double headPercentage = (double) (heads*100)/n;
        double tailPercentage = (double) (tails*100)/n;

        System.out.println("Number of heads:"+heads);
        System.out.println("Number of tails:"+tails);

        System.out.printf("Heads Percentage:%.2f%%\n",headPercentage);
        System.out.printf("Tails Percentage:%.2f%%\n",tailPercentage);
    }
}
