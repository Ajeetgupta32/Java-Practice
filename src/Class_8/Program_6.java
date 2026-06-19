package Class_8;

public class Program_6 {

    public void countEvenOdd() {
        int[] arr = {10, 23, 45, 66, 78, 91, 34, 55};
        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even numbers count: " + evenCount);
        System.out.println("Odd numbers count: " + oddCount);
    }

    public static void main(String[] args) {
        Program_6 obj = new Program_6();
        obj.countEvenOdd();
    }
}