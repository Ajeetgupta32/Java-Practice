package Pratice2;

class Student {
    String name;
    int age;
    int roll_no;
    double mark;

    Student() {
        this.name = "Ajeet Gupta";
        this.age = 25;
        this.roll_no = 9;
        this.mark = 56;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + roll_no);
        System.out.println("Mark: " + mark);
    }
}

public class defaultConstrutor {
    public static void main(String[] args) {

        Student s = new Student();
        s.display();

    }
}