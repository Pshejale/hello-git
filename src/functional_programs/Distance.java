package functional_programs;

public class Distance {

    public static double calculateDistance(int x, int y) {

        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Provide two integer arguments: x and y.");
            return;
        }

        try {
            int x = Integer.parseInt(args[0]);
            int y = Integer.parseInt(args[1]);

            double distance = calculateDistance(x, y);

            System.out.println("Point: (" + x + ", " + y + ")");

            System.out.println("Distance from origin: " + distance);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integers.");
        }
    }
}