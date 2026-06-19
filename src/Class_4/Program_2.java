package Class_4;

import java.util.Scanner;

public class Program_2 {
    public static void main(String[] args) {
        int[] Operations = operator();
        System.out.println("The sum of two numbers is " + Operations[0]);
        System.out.println("The multiplication of two numbers is " + Operations[1]);
        System.out.println("The division of two numbers is " + Operations[2]);
        System.out.println("The remainder is " + Operations[3]);
    }

    public static int[] operator() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        int mul = num1 * num2;
        int div = num2 != 0 ? num1 / num2 : 0;
        int remainder = num2 != 0 ? num1 % num2 : 0;

        return new int[] {sum, mul, div, remainder};
    }
}