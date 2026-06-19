package class_15;
import java.util.ArrayList;
import java.util.Scanner;
public class SecondClass {
    public static void main(String[] args) {
        ArrayList<String> studentNames = new ArrayList<>();
        studentNames.add("Alice");
        studentNames.add("Bob");
        studentNames.add("Charlie");
        studentNames.add("David");
        System.out.println("--- List of Students (from class_15) ---");
        for (String name : studentNames) {
            System.out.println(name);
        }
        System.out.println("Total students: " + studentNames.size());
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a name to search for: ");
        String nameToFind = scanner.nextLine();
        if (studentNames.contains(nameToFind)) {
            System.out.println("Check result: '" + nameToFind + "' was FOUND in the list.");
        } else {
            System.out.println("Check result: '" + nameToFind + "' was NOT found in the list.");
        }
        scanner.close();
    }
}