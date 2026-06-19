package Class_18;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter Percentage: ");
        double percentage = sc.nextDouble();

        Student s1 = new Student(name, rollNo, percentage);

        StudentService service = new StudentService(s1);

        service.showDetails();
        service.checkResult();

        sc.close();
    }
}