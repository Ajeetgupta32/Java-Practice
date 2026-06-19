package Class_7;

public class Program_2 {
    public void sumOfElements(int[] numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("Sum of elements: " + sum);
    }

    public static void main(String[] args) {
        Program_2 obj = new Program_2();
        int[] arr = {10, 20, 30,25,35,25,50, 40, 50};
        obj.sumOfElements(arr);
    }
}