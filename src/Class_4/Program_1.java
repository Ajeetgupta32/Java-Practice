package Class_4;

import java.util.Scanner;

public class Program_1 {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the first number: ");
    int num1 = input.nextInt();
    System.out.print("Enter the second number: ");
    int num2 = input.nextInt();
    int sumOfTwoNumbers = additon(num1,num2);
    System.out.println("The sum of two numbers is "+sumOfTwoNumbers);


}
public static int additon(int num1,int num2){
    int sum=num1+num2;
    return sum;
}
}
