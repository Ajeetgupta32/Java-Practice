package Class_5;

import java.util.Scanner;

public class Program_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int number = input.nextInt();
        displayTable(number);
    }
    public static void displayTable(int number) {
        int count = 1;
        while (count <= 10) {
            System.out.println( (number * count));
            count++;
        }
    }
}