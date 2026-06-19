package javaTest;

import java.util.Scanner;
import java.util.function.Predicate;

public class leepyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        Predicate<Integer> isLeapYear = y -> (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0);
        if (isLeapYear.test(year)) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }
}