package ClassProblems;

// Parent class
class Avenger {

    // Common variable
    String location = "New York";

    // Common responsibilities
    void saveEarth() {
        System.out.println("Saving Earth...");
    }

    void helpPeople() {
        System.out.println("Helping People...");
    }
}

// Child class
class SpiderMan extends Avenger {

    // Child-specific variable
    String power = "Webbing";

    // Child-specific method
    void usePower() {
        System.out.println("Spiderman uses " + power);
    }

    // Display details
    void showDetails() {
        System.out.println("Spiderman Details...");
        System.out.println("Spiderman Location: " + location);
        System.out.println("Spiderman Power: " + power);
    }
}

// Main class
public class AvengerApp {

    public static void main(String[] args) {

        // Creating child class object
        SpiderMan sp = new SpiderMan();

        // Calling parent class methods
        sp.saveEarth();
        sp.helpPeople();

        // Calling child class methods
        sp.usePower();
        sp.showDetails();
    }
}
