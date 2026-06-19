package Pratice2;


import java.util.Scanner;

class employeeDetails{
    String name;
    int age;
    double salary;
    String email;
    int phone;
    employeeDetails(String name, int age, double salary, String email, int phone) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.email = email;
        this.phone = phone;

    }
    public void  display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Salary: "+salary);
        System.out.println("Email: "+email);
        System.out.println("Phone: "+phone);
    }
}
public class ParameterizedConstructor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter your email: ");
        String email = sc.next();
        System.out.print("Enter your phone: ");
        int phone = sc.nextInt();
        employeeDetails emp = new employeeDetails(name, age, salary, email, phone);
        emp.display();
    }
}
