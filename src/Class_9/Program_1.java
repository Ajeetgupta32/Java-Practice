package Class_9;

import java.util.Scanner;

public class Program_1 {
    public void lengthOfString() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        str = str.toLowerCase();

        int length = str.length(); // Calculate length
        System.out.println("Length of the string is: " + length);
    }

    public static void main(String[] args) {
        Program_1 obj = new Program_1();
        obj.lengthOfString();
    }
}