package basic_programs;

public class PowerOf2 {
    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Please provide the value of N");
            return;
        }

        int n;

        try {
            n = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid integer.");
            return;
        }

        if (n < 0 || n >= 31) {
            System.out.println("N must be between 0 and 30.");
            return;
        }

        int power = 1;

        for (int i = 0; i <= n; i++) {
            System.out.println("2^" + i + " = " + power);

            if (i < n) {
                power = power * 2;
            }
        }
    }
}