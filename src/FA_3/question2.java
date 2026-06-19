package FA_3;

import java.util.Scanner;

class DivisionCalculator1 {
    int num1;
    int num2;

    public void readNumbers(Scanner sc) {
        System.out.print("Enter the num1: ");
        this.num1 = sc.nextInt();
        System.out.print("Enter the num2: ");
        this.num2 = sc.nextInt();
    }

    public void performOperations() {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 20, 30};

        try {
            int result = this.num1 / this.num2;
            System.out.println("The result of " + this.num1 + " / " + this.num2 + " is: " + result);
            System.out.print("Enter index to access array element: ");
            int index = sc.nextInt();
            System.out.println("Array element at index " + index + " is: " + arr[index]);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");
        }

        sc.close();
    }
}

public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DivisionCalculator1 calculator = new DivisionCalculator1();
        calculator.readNumbers(sc);
        calculator.performOperations();

        sc.close();
    }
}
