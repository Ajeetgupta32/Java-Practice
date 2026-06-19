package class_15;

import java.util.ArrayList;

class StudentDemo {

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

        System.out.println("------------------------");
        System.out.println("Total students: " + studentNames.size());
    }
}