package Question2;

import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the base of the triangle = : ");
        int base = input.nextInt();
        System.out.print("Enter the height of the triangle = : ");
        int height = input.nextInt();
        double area = (base*height)*.5;
        System.out.println("Area of the triangle ="+area);
    }
}
