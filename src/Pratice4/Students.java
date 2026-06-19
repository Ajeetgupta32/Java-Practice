package Pratice4;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Parent Display Method");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    String course;
    int roll_no;

    Student(String name, int age, String course, int roll_no) {
        super(name, age); 
        this.course = course;
        this.roll_no = roll_no;
    }

    public void display() {
        super.display();
        System.out.println("Accessing Parent Members:");
        System.out.println("Name (from parent): " + super.name);
        System.out.println("Age (from parent): " + super.age);

        System.out.println("Course: " + course);
        System.out.println("Roll No: " + roll_no);
    }
}

public class Students {
    public static void main(String[] args) {
        Student s = new Student("Ajeet", 20, "Btech", 101);
        s.display();
    }
}