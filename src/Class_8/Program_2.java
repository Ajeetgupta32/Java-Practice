package Class_8;

public class Program_2 {
    public void SumanAverage() {
        int[] arr = {10, 20, 30, 40, 50,35};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double average = (double) sum / arr.length;
        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average of array elements: " + average);
    }
    public static void main(String[] args) {
        Program_2 obj = new Program_2();
        obj.SumanAverage();
    }
}