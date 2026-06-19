package Class_8;

public class Program_1 {
    public void maximumMinimum() {
        int[] arr = {25, 236, 35, 38, 46, 32, 48, 86, 9, 89, 97, 98, 98, 78};
        int maximum = arr[0];
        int minimum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maximum) {
                maximum = arr[i];
            }
            if (arr[i] < minimum) {
                minimum = arr[i];
            }
        }
        System.out.println("Maximum: " + maximum);
        System.out.println("Minimum: " + minimum);
    }
    public static void main(String[] args) {
        Program_1 obj = new Program_1();
        obj.maximumMinimum();
    }
}