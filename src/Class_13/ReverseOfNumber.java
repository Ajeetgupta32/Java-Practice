package Class_13;

import java.io.FileWriter;
import java.io.IOException;

public class ReverseOfNumber {
    public static void main(String[] args) {
        int originalNumber = 98765;
        int reversedNumber = 0;
        int numberToProcess = originalNumber;
        
        while (numberToProcess != 0) {
            int digit = numberToProcess % 10;
            reversedNumber = reversedNumber * 10 + digit;
            numberToProcess /= 10;
        }
        String fileName = "section_c.txt";
        String contentToWrite = String.valueOf(reversedNumber);

        try (FileWriter fileWriter = new FileWriter(fileName)) {
            fileWriter.write(contentToWrite);
            fileWriter.flush();

            System.out.println("Successfully reversed the number " + originalNumber + " and wrote it to the file.");
            System.out.println("File Name: " + fileName);
            System.out.println("Content Written: " + contentToWrite);

        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
}
