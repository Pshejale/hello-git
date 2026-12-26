package ClassProblems;

// Parent class
class Vehicle {

    String brand = "Toyota";

    void startEngine() {
        System.out.println("Vehicle engine started...");
    }

    void stopEngine() {
        System.out.println("Vehicle engine stopped...");
    }
}

// Child class inheriting from Vehicle
class Car extends Vehicle {

    String model = "Fortuner";

    void drive() {
        System.out.println("Driving the " + model);
    }

    void showDetails() {
        System.out.println("Car Details...");
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Model: " + model);
    }
}

// Main class
public class VehicleApp {

    public static void main(String[] args) {

        // Creating child class object
        Car c = new Car();

        // Calling parent class methods
        c.startEngine();
        c.stopEngine();

        // Calling child class methods
        c.drive();
        c.showDetails();
    }
}