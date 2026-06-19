package Class_18;

class StudentService {

    private Student student;   // Dependency

    // Constructor Injection
    public StudentService(Student student) {
        this.student = student;
    }

    public void showDetails() {
        student.display();
    }

    public void checkResult() {
        if (student.getPercentage() >= 40) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}