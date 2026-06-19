package Class_11;

class Student {
    String name;
    int roll_no;

    Student() {
        name = "Ajeet Gupta";
        roll_no = 12345;
        System.out.println("Student object created and initialized.");
    }

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll_no);
    }
}

public class Program_1 {
    public static void main(String[] args) {
        Student student1 = new Student();

        System.out.println("\nDisplaying student details:");
        student1.showDetails();
    }
}