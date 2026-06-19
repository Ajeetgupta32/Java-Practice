package Exception;

class Testage {
    public static void checkage(int age) throws Exception {
        if (age < 10) {
            throw new Exception("underAge");
        } else {
            System.out.println("Age is valid: " + age);
        }
    }
}

public class Program1 {
    public static void main(String[] args) {
        try {
            Testage.checkage(15);
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}