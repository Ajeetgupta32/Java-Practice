package Class_9;

import java.util.Scanner;

public class Program_5 {
    public void wordsInStrings() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String trimmedInput = input.trim();

        if (trimmedInput.isEmpty()) {
            System.out.println("Word count: 0 🤷");
        } else {
            String[] words = trimmedInput.split("\\s+");

            System.out.println("Word count: " + words.length + " 📝");
        }

        sc.close();
    }

    public static void main(String[] args) {
        Program_5 obj = new Program_5();
        obj.wordsInStrings();
    }
}