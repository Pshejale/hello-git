abstract class Car {

    abstract void start();
}

class PetrolCar extends Car {

    @Override
    void start() {
        System.out.println("Petrol car starts using spark ignition");
    }
}

class DieselCar extends Car {

    @Override
    void start() {
        System.out.println("Diesel car starts using compression ignition");
    }
}

class ElectricCar extends Car {

    @Override
    void start() {
        System.out.println("Electric car starts using battery and motor");
    }
}

public class CarAbstract {

    public static void main(String[] args) {

        Car petrol = new PetrolCar();
        Car diesel = new DieselCar();
        Car electric = new ElectricCar();

        petrol.start();
        diesel.start();
        electric.start();
    }
}