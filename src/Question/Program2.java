package Question;

import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Number: ");
        int num = sc.nextInt();
        if(num>0){
            System.out.println("The given number is positive");
        } else if (num<0) {
            System.out.println("The given number is negative");
        }else{
            System.out.println("The given number is zero");
        }
    }
}