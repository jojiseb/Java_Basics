package OOP.Abstraction;

abstract class VehicleEx {
    protected final String brand;
    protected int speedKmh;
    protected boolean engineRunning;

    VehicleEx(String brand) {
        this.brand = brand;
        speedKmh = 0;
        engineRunning = false;
        System.out.println("Initialized Vehicle base for : "+this.brand);
    }


    abstract void start();

    void accelerate(int delta) {
        if(!engineRunning) {
            System.out.println("Can't accelerate when engine is off.");
            return;
        }

        speedKmh = speedKmh + delta;
        System.out.println(brand+" speed : "+speedKmh+" km/h");
    }

    void stop() {
        speedKmh = 0;
        engineRunning = false;
        System.out.println(brand+" stopped.");
    }
}


class CarEx extends VehicleEx {
    private final int doors;

    CarEx(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }

    @Override
    void start() {
        engineRunning = true;
        System.out.println(brand+" ( "+doors+" doors) engine started.");
    }
}

class BikeEx extends VehicleEx {
    private final boolean hasGear;

    BikeEx(String brand, boolean hasGear) {
        super(brand);
        this.hasGear = hasGear;
    }

    @Override
    void start() {
        engineRunning = true;
        System.out.println(brand+" bike (gear="+ hasGear + ") ready to ride.");
    }
}



public class AbstractConstructorFieldsEx {
    public static void main(String[] args) {
        VehicleEx car = new CarEx("Maruti Omni", 4);
        car.accelerate(50);
        car.start();
        car.accelerate(60);
        car.stop();
        System.out.println();
        VehicleEx bike = new BikeEx("Gixxer", true);
        bike.accelerate(60);
        bike.start();
        bike.stop();
    }
}
