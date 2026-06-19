package Class_8;

public class Program_4 {
    public void sortArrayEasy() {
        int[] arr = {45, 12, 78, 34, 89, 23};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    public static void main(String[] args) {
        Program_4 obj = new Program_4();
        obj.sortArrayEasy();
    }
}