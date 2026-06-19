package Class_8;

public class Program_5 {

    public void findSecondLargest() {
        int[] arr = {45, 12, 78, 34, 89, 23};
        int max = arr[0];
        int secondMax = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }

        System.out.println("Second largest element: " + secondMax);
    }

    public static void main(String[] args) {
        Program_5 obj = new Program_5();
        obj.findSecondLargest();
    }
}