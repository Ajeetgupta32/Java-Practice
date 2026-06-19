package javaTest;

import java.util.Scanner;

public class grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter grade in percentage");
        int score = sc.nextInt();
        String grade = switch (score) {
            case 90 -> {
                System.out.println("You are a 90 grade.");
                yield "A";
            }
            case 70 -> {
                System.out.println("You are a 70 grade.");
                yield "B";
            }
            case 50 -> {
                System.out.println("You are a 50 grade.");
                yield "C";
            }
            default -> {
                if(score<0 || score>100){
                    System.out.println("Invalid grade entered");
                }
                yield "F";
            }
        };
        System.out.println("Your grade is "+grade);
        sc.close();
    }
}
