package Class_11;

class Employee {
    String name;
    int accountNumber;
    int age;
    int salary;

    Employee(String name, int accountNumber, int age, int salary) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.age = age;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name is: " + name);
        System.out.println("Account Number is: " + accountNumber);
        System.out.println("Age is: " + age);
        System.out.println("Salary is: " + salary);
    }
}

public class program_4 {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Ajeet Gupta", 9876, 25, 500000);
        Employee emp2 = new Employee("Ashish", 5432, 30, 75000);
        Employee emp3 = new Employee("Aditya", 1010, 28, 62000);

        System.out.println("--- Details for Employee 1 ---");
        emp1.displayDetails();

        System.out.println("\n--- Details for Employee 2 ---");
        emp2.displayDetails();

        System.out.println("\n--- Details for Employee 3 ---");
        emp3.displayDetails();
    }
}