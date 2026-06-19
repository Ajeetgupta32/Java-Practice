package FA_1;

public class Question_1 {
    public static void main(String[] args) {
        int rowsUp = 10;
        int rowsDown = 9;
        int i = 0;
        while (i < rowsUp) {
            int j = 0;
            while (j <= i) {
                System.out.print(" * ");
                j++;
            }
            System.out.println();
            i++;
        }
        i = 0;
        while (i < rowsDown) {
            int j = 0;
            while (j < rowsDown - i) {
                System.out.print(" * ");
                j++;
            }
            System.out.println();
            i++;
        }
    }
}