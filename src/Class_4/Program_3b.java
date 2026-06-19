package Class_4;

import java.util.Scanner;

public class Program_3b {
    public void  mathematicalOperations(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number :");
        int firstNumber = input.nextInt();
        System.out.print("Enter second number :");
        int secondNumber = input.nextInt();
        int sum = firstNumber + secondNumber;
        System.out.println("The sum is : "+sum);
        int sub = firstNumber - secondNumber;
        System.out.println("The subtraction is : "+sub);
        int mul = firstNumber * secondNumber;
        System.out.println("The multiplication is : "+mul);
        int div = firstNumber / secondNumber;
        System.out.println("The division is : "+div);

    }
}
