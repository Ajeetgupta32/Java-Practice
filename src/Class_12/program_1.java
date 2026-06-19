package Class_12;

import java.util.Scanner;

class DivisionCalculator {
    public int num1;
    public int num2;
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
}

public class program_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DivisionCalculator calculator = new DivisionCalculator();
        calculator.readNumbers(sc);
        calculator.performDivision();
        sc.close();
    }
}