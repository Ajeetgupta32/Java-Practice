package Question2;

import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the principle of interest ");
        int principle = input.nextInt();
        System.out.print("Enter the Rate of the interest");
        int rate = input.nextInt();
        System.out.print("Enter the time duration ");
        int time = input.nextInt();
        double interest = (principle*rate*time)/100;
        System.out.println("interest ="+interest);

    }
}
