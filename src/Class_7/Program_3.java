//package Class_7;
//
//import java.util.Scanner;
//
//public class Program_3 {
//    boolean found = false;
//    public void repeatedNumbers(int[] arr, int userNumber) {
//        int find = 0;
//        for (int num : arr) {
//            if (num == userNumber) {
//                find++;
//            }
//        }
//        if (find > 1) {
//            found = true;
//            System.out.println("Yes, the number " + userNumber + " is repeated " + find + " times.");
//        } else if (find == 1) {
//            System.out.println("The number " + userNumber + " occurs only once.");
//        } else {
//            System.out.println("The number " + userNumber + " is not found in the array.");
//        }
//    }
//    public static void main(String[] args) {
//        int[] numbers = {};
//        Scanner scan = new Scanner(System.in);
//        System.out.println("Enter the number to check if it is repeated:");
//        int number = scan.nextInt();
//        Program_3 obj = new Program_3();
//        obj.repeatedNumbers(numbers, number);
//    }
//}
package Class_7;

import java.util.Scanner;

public class Program_3 {
    boolean found = false;
    public void repeatedNumbers(int[] arr, int userNumber) {
        int find = 0;
        for (int num : arr) {
            if (num == userNumber) {
                find++;
            }
        }
        if (find > 1) {
            found = true;
            System.out.println("Yes, the number " + userNumber + " is repeated " + find + " times.");
        } else if (find == 1) {
            System.out.println("The number " + userNumber + " occurs only once.");
        } else {
            System.out.println("The number " + userNumber + " is not found in the array.");
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int size = scan.nextInt();
        int[] numbers = new int[size];
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scan.nextInt();
        }
        System.out.print("Enter the number to check if it is repeated: ");
        int number = scan.nextInt();
        Program_3 obj = new Program_3();
        obj.repeatedNumbers(numbers, number);
    }
}