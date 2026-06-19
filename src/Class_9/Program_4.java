//count vowels and consonats
package Class_9;

import java.util.Scanner;

public class Program_4 {
    public void vowelsAndConsonants() {
        int vowelCount = 0;
        int consonantCount = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        str=str.toLowerCase();
        for (int i=0; i<str.length(); i++) {
            char ch=str.charAt(i);
            if (ch>='a' && ch<='z') {
                if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
                    vowelCount++;
                } else {
                    consonantCount++;
                }
            }
        }
        System.out.println("Total Vowels:"+vowelCount);
        System.out.println("Total Consonants:"+consonantCount);
        sc.close();
    }
    public static void main(String[] args) {
        Program_4 obj = new Program_4();
        obj.vowelsAndConsonants();
    }
}