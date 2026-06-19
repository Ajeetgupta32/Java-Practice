package Class_17;

import java.util.*;

class Employee implements Comparable<Employee> {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int compareTo(Employee e) {
        return Double.compare(this.salary, e.salary);
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class program5 {
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(1, "Ajeet", 50000));
        list.add(new Employee(2, "Ashish", 30000));
        list.add(new Employee(3, "Aditya", 70000));

        Collections.sort(list);

        System.out.println("Sorted by Salary (Ascending):");
        for(Employee e : list) {
            System.out.println(e);
        }
    }
}