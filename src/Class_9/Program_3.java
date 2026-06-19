package Class_9;

import java.util.Scanner;

public class Program_3 {
    public void checkPalindrome() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String realString = sc.nextLine();
        String resverseString = "";
        for (int i = realString.length() - 1; i >= 0; i--) {
            resverseString = resverseString + realString.charAt(i);
        }
        if (realString.equalsIgnoreCase(resverseString)) {
            System.out.println("The string '" + realString + "' is a palindrome.");
        } else {
            System.out.println("The string "+ realString +" is not a palindrome.");
        }
        sc.close();
    }
    public static void main(String[] args) {
        Program_3 obj = new Program_3();
        obj.checkPalindrome();
    }
}