package Class_5;

import java.util.Scanner;

public class Program_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number:");
        int number = input.nextInt();
        int sum = sumOfDigits(number);
        System.out.println("Sum of digits: " + sum);
        input.close();
    }

    public static int sumOfDigits(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }
}
