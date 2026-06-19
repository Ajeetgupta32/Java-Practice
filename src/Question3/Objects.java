package Question3;
import java.util.Scanner;
class Car {
    int fuel;

    public void addFuel(int liters) {
        fuel = liters;
        System.out.println("Fuel added: " + fuel + " liters");
    }

    public void start() {
        System.out.println("The car is started");
    }

    public void driving() {
        System.out.println("You are in driving mode");
        while (fuel > 0) {
            System.out.println("Driving... Fuel remaining: " + fuel + " liters");
            fuel=fuel-5;
        }
        System.out.println("Fuel over!");
    }
    public int fuelInLiters() {
        return fuel;
    }
    public void stop() {
        System.out.println("The car is stopped");
    }
}
public class Objects {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Car c = new Car();
        System.out.print("Enter fuel to add in liters: ");
        int fuelLiters = input.nextInt();
        c.addFuel(fuelLiters);
        c.start();
        c.driving();
        System.out.println("Remaining fuel: " + c.fuelInLiters() + " liters");
        c.stop();
    }
}
