package Class_8;

public class Program_7 {

    public void copyArray() {
        int[] original = {10, 20, 30, 40, 50};
        int[] copy = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }

        System.out.println("Copied array:");
        for (int i = 0; i < copy.length; i++) {
            System.out.print(copy[i] + " ");
        }
    }

    public static void main(String[] args) {
        Program_7 obj = new Program_7();
        obj.copyArray();
    }
}