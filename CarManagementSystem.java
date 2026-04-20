import java.util.*;
interface Vehicle {
    void start();
}
class Engine {
    private int speed;  

    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
class Car extends Engine implements Vehicle {
    public void start() {
        System.out.println("Car starts with speed: " + getSpeed());
    }
}
public class CarManagementSystem {
    public static void main(String[] args) {

        Car c = new Car();
        c.setSpeed(120);
        Vehicle v = c;
        v.start();
    }
}