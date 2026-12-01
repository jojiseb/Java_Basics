package OOP.Abstraction;

abstract class VehicleTest {
    private int speedKmh;
    protected boolean engineRunning;

    protected VehicleTest() {
        this.speedKmh = 0;
        this.engineRunning = false;
    }

    public int getSpeedKmh() {
        return speedKmh;
    }

    protected void setSpeedKmh(int targetSpeed) {
        if(targetSpeed < 0) {
            this.speedKmh = 0;
        }
        else if(targetSpeed > 200) {
            this.speedKmh = 200;
        }
        else {
            this.speedKmh = targetSpeed;
        }
    }

    public void accelerate(int delta) {
        setSpeedKmh(this.speedKmh + delta);
    }

    public abstract void start();
}

class CarTest extends VehicleTest {
    @Override
    public void start() {
        System.out.println("Car is starting");
        engineRunning = true;
        setSpeedKmh(20);
    }

    public void boost() {
        accelerate(300);
    }
}

public class VisibilityEx {
    public static void main(String[] args) {
        CarTest carTest = new CarTest();
        carTest.start();
        carTest.boost();
        System.out.println("Final Speed : "+carTest.getSpeedKmh()+" km/h");
    }
}
