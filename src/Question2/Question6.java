package Question2;

import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the principle : ");
        double p = input.nextDouble();
        System.out.print("Enter interest rate : ");
        double r = input.nextDouble();
        System.out.print("Enter time : ");
        int t = input.nextInt();
        input.nextLine();
        double rate = r/100;
        double compound =  p * Math.pow((1 + rate), t);
        System.out.print("The compound interest rate is : "+compound);

    }
}
