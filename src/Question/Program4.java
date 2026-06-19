package Question;

import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your First  Number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter Your Second Number: ");
        int num2 = sc.nextInt();
        System.out.print("Enter Your Third Number: ");
        int num3 = sc.nextInt();
        if(num1>num2 && num1>num3){
            System.out.println("Num1 is greater");
        }else if(num2>num1 && num2>num3){
            System.out.println("Num2 is greater");
        }else if(num3>num1 && num3>num2){
            System.out.println("Num3 is greater");
        }
    }
}