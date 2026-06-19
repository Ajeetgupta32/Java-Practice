//package Trial;
//
//import java.util.Scanner;
//
//public class trial_1 {
//    public static void main(String[] args) {
//        int [] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        for (int i = 0; i < array.length; i++) {
//            System.out.println(array[i]);
//        }
//
//    }
//}

package Trial;
import java.util.Scanner;

public class trial_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int original = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;         // Get last digit
            reversed = reversed * 10 + digit; // Append digit
            num = num / 10;               // Remove last digit
        }

        if (original == reversed) {
            System.out.println(original + " is a palindrome.");
        } else {
            System.out.println(original + " is NOT a palindrome.");
        }
    }
}
