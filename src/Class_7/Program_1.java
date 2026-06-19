package Class_7;

import java.util.Scanner;

public class Program_1 {
    boolean isFound = false;
    public void searchNumber(int [] marks ,int userNumber) {
        int i=0;
        while(i<marks.length){
            if(marks[i]==userNumber){
                System.out.println("The number is found at index:"+i);
                isFound = true;
                break;
            }
            i++;
        }
        if(!isFound){
            System.out.println("The number is not found:");
        }
    }
    public static void main(String[] args) {
        int [] marks = {75,74,79,87,54,77,57,44};
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the number you want to search:");
        int userNumber = scan.nextInt();
        Program_1 myObj = new Program_1();
        myObj.searchNumber(marks,userNumber);
    }
}