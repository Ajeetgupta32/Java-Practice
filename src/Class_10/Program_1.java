package Class_10;

class Student {
    private String name;
    private int rollNumber;
    private int marks;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;

    }
    public int getRollNumber() {
        return rollNumber;
    }
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }
    public int getMarks() {
        return marks;
    }
    public void setMarks(int marks) {
        this.marks = marks;
    }
}

public class Program_1 {
   public static void main(String[] args) {
       Student s1 = new Student();
       s1.setName("Aditya");
       s1.setRollNumber(1);
       s1.setMarks(2);
       Student s2 = new Student();
       s2.setName("Ajeet Gupta");
       s2.setRollNumber(2);
       s2.setMarks(3);

       System.out.println(s1.getName() + " " + s1.getRollNumber() + " " + s1.getMarks());
       System.out.println(s2.getName() + " " + s2.getRollNumber() + " " + s2.getMarks());

   }

}