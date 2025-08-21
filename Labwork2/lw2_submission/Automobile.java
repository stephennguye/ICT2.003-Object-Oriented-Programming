package Labwork2.lw2_submission;

public class Automobile {
    private double fuel;
    private double speed;
    private String license;

    public Automobile(double fuel, double speed, String license) {
        this.fuel = fuel;
        this.speed = speed;
        this.license = license;
    }

    public void accelerate(double pedalPressure) {
        if (fuel > 0) {
            speed += pedalPressure;
            fuel -= 0.1 * pedalPressure; // consume fuel
        }
    }

    public void decelerate(double pedalPressure) {
        speed = Math.max(0, speed - pedalPressure);
    }

    public void printStatus() {
        System.out.println("License: " + license + ", Speed: " + speed + ", Fuel: " + fuel);
    }

    public static void main(String[] args) {
        Automobile car = new Automobile(4.5, 34, "29JAD");
        car.accelerate(4);
        car.decelerate(5);
        car.printStatus();
    }
}
