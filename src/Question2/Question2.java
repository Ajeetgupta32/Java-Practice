package Question2;

import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first side of Rectangle: ");
        int num1 = input.nextInt();
        System.out.print("Enter the second side of Rectangle: ");
        int num2 = input.nextInt();
        System.out.print("Enter the third side of Rectangle: ");
        int num3 = input.nextInt();
        System.out.print("Enter the fourth side of Rectangle: ");
        int num4 = input.nextInt();
        double perimeter = num1+num2+num3+num4;
        System.out.println("perimeter of a Rectangle ="+perimeter);
    }
}
