package Question3;

import java.util.Scanner;

public class CarClass {
    public static void main(String[] args) {
        int[] details = carDetail();
        System.out.println("Fuel added (liters): " + details[0]);
        System.out.println("Fuel consumed (liters): " + details[1]);
        System.out.println("Remaining fuel (liters): " + details[2]);
    }
    public static int[] carDetail() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the fuel added in liters: ");
        int addFuel = input.nextInt();
        System.out.println("The car is started");
        System.out.println("You are in driving mode");
        System.out.print("Enter the fuel consumed in liters: ");
        int consumeFuel = input.nextInt();
        int remainingFuel = addFuel - consumeFuel;
        System.out.println("Remaining fuel is " + remainingFuel + " liters");
        System.out.println("The car stopped");
        return new int[]{addFuel, consumeFuel, remainingFuel};
    }
}
