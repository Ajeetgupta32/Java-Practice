package Fa_2;

public class Second_greater {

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

    public void findSecondSmallest() {
        int[] arr = {45, 12, 78, 34, 89, 23};
        int min = arr[0];
        int secondMin = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                secondMin = min;
                min = arr[i];
            } else if (arr[i] < secondMin && arr[i] != min) {
                secondMin = arr[i];
            }
        }

        System.out.println("Second smallest element: " + secondMin);
    }

    public static void main(String[] args) {
        Second_greater obj = new Second_greater();
        obj.findSecondLargest();
        obj.findSecondSmallest();
    }
}
