package Question;

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your First Number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter Your Second Number: ");
        int num2 = sc.nextInt();
        if(num1>num2){
            System.out.println("Number first is greater than the Second Number");
        }else if(num2>num1){
            System.out.println("Number second is greater than the First Number");
        }else {
            System.out.println("Both numbers are equal");
        }
    }
}