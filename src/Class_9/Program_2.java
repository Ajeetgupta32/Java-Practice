package Class_9;

import java.util.Scanner;

public class Program_2 {
    public String reverseString(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        Program_2 obj = new Program_2();
        String str = obj.reverseString(input);
        System.out.println("Reversed string: " + str);
    }
}