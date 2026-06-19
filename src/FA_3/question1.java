package FA_3;

import java.util.Scanner;

class DivisionCalculator {
    int num1;
    int num2;
    public void readNumbers(Scanner sc) {
        System.out.print("Enter the num1: ");
        this.num1 = sc.nextInt();
        System.out.print("Enter the num2: ");
        this.num2 = sc.nextInt();
    }
    public void performDivision() {
        try {
            int result = this.num1 / this.num2;
            System.out.println("The result of " + this.num1 + " / " + this.num2 + " is: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
    }
    public void accessArray() {
        int[] arr = {10, 20, 30};
        try {
            System.out.print("Enter index to access array element: ");
            Scanner sc = new Scanner(System.in);
            int index = sc.nextInt();
            System.out.println("Array element at index " + index + " is: " + arr[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");
        }
    }
}
public class question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DivisionCalculator calculator = new DivisionCalculator();
        calculator.readNumbers(sc);
        calculator.performDivision();
        calculator.accessArray();
        sc.close();
    }
}
