package Class_6;

import java.util.Scanner;

public class Program_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the chosen number:");
        int chosenNumber = scan.nextInt();
        int[] numberChoose = {20, 35, 65, 14, 50, 48, 24, 57, 56, 65, 8};
        boolean found = false;
        for (int j = 0; j < numberChoose.length; j++) {
            if (numberChoose[j] == chosenNumber) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Number found");
        } else {
            System.out.println("Number not found");
        }
    }
}