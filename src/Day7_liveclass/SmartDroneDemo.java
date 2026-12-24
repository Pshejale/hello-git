package Day7_liveclass;

interface Flying {
    void fly(int altitude);
}

interface Recording {
    void recordVideo(String resolution);
}

interface Delivery {
    void deliver(String location);
}

class SmartDrone implements Flying, Recording, Delivery {

    @Override
    public void fly(int altitude) {
        System.out.println("Drone flying at " + altitude + " meters");
    }

    @Override
    public void recordVideo(String resolution) {
        System.out.println("Recording video in " + resolution);
    }

    @Override
    public void deliver(String location) {
        System.out.println("Delivering package to " + location);
    }
}

public class SmartDroneDemo {
    public static void main(String[] args) {

        SmartDrone drone = new SmartDrone();

        drone.fly(100);
        drone.recordVideo("4K");
        drone.deliver("\"TO other world\"");
    }
}