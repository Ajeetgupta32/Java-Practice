package Class_17;

class Student{
    String name;
    int roll_no;
    Student(String name,int roll_no){
        this.name=name;
        this.roll_no=roll_no;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Roll No: "+roll_no);
    }
}
public class program2 {
    public static void main(String[] args) {
        Student student = new Student("Ajeet gupta",25);
        student.display();
    }
}
