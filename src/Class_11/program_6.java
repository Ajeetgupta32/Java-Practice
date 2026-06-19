package Class_11;
class employeeDetails{
    String name;
    int salary;

    employeeDetails(String name) {
        this.name = name;
    }
    employeeDetails(String name, int salary) {
        this.salary = salary;
        this.name = name;
    }
    public void  showDetails(){
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }

}

public class program_6 {
    public static void main(String[] args) {
        employeeDetails emp1 = new employeeDetails("John");
        employeeDetails emp2 = new employeeDetails("Ajeet",25000);
        emp1.showDetails();
        emp2.showDetails();
    }
}
