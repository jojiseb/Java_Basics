package OOP.Abstraction;

abstract class Vehicle {

    Vehicle() {
        System.out.println("Vrooooommm..");
    }

    abstract void start();

    void stop() {
        System.out.println("Vehicle stopped");
    }
}

class Car extends Vehicle {

    Car() {
        System.out.println("Car sounds...");
    }

    @Override
    void start() {
        System.out.println("Car is starting..");
    }

}

public class AbstractClassEx {
    public static void main(String[] args) {
        Vehicle vehicle = new Car();
        vehicle.start();
        vehicle.stop();
    }
}
