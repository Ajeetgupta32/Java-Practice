package Class_8;

public class Program_8 {

    public void bubbleSortAscending() {
        int[] arr = {45, 12, 78, 34, 89, 23};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted array in ascending order:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        Program_8 obj = new Program_8();
        obj.bubbleSortAscending();
    }
}