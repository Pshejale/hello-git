package functional_programs;

public class WindChill {

    public static double calculateWindChill(double t, double v) {

        return 35.74 + 0.6215 * t + (0.4275 * t - 35.75) * Math.pow(v, 0.16);
    }

    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Provide temperature and wind speed.");
            return;
        }

        try {
            double t = Double.parseDouble(args[0]);
            double v = Double.parseDouble(args[1]);

            if (!Double.isFinite(t) || Math.abs(t) > 50) {
                System.out.println("Temperature must be between -50 and 50.");
                return;
            }

            if (!Double.isFinite(v) || v < 3 || v > 120) {
                System.out.println("Wind speed must be between 3 and 120.");
                return;
            }

            double w = calculateWindChill(t, v);

            System.out.println("Temperature: " + t + " F");
            System.out.println("Wind Speed: " + v + " mph");
            System.out.printf("Wind Chill: %.2f F%n", w);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric arguments.");
        }
    }
}