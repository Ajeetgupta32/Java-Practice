package JavaGame;

import java.util.Random;
import java.util.Scanner;

public class guessTheNumber {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        System.out.println("🎮 Welcome to Guess The Number Game!");

        boolean playAgain = true;

        while (playAgain) {

            // 🎚️ Difficulty Selection
            System.out.println("\nChoose Difficulty:");
            System.out.println("1. Easy (1-50, 10 attempts)");
            System.out.println("2. Medium (1-100, 7 attempts)");
            System.out.println("3. Hard (1-200, 5 attempts)");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();

            int maxNumber = 100;
            int maxAttempts = 7;

            switch (choice) {
                case 1:
                    maxNumber = 50;
                    maxAttempts = 10;
                    break;
                case 2:
                    maxNumber = 100;
                    maxAttempts = 7;
                    break;
                case 3:
                    maxNumber = 200;
                    maxAttempts = 5;
                    break;
                default:
                    System.out.println("Invalid choice! Default Medium selected.");
            }

            int target = random.nextInt(maxNumber) + 1;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\n🤔 Guess the number between 1 and " + maxNumber);

            // 🔁 Game Loop
            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");

                if (!input.hasNextInt()) {
                    System.out.println("❌ Invalid input! Enter a number.");
                    input.next();
                    continue;
                }

                int guess = input.nextInt();
                attempts++;

                if (guess == target) {
                    System.out.println("🎉 Correct! You guessed it in " + attempts + " attempts.");

                    int score = (maxAttempts - attempts + 1) * 10;
                    System.out.println("🏆 Your Score: " + score);

                    guessedCorrectly = true;
                    break;
                } else if (guess > target) {
                    System.out.println("📉 Too High!");
                } else {
                    System.out.println("📈 Too Low!");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            // 😢 If user fails


            if (!guessedCorrectly) {
                System.out.println("💀 Game Over! The correct number was: " + target);
            }

            // 🔁 Replay Option
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = input.next();

            if (!response.equalsIgnoreCase("yes")) {
                playAgain = false;
                System.out.println("👋 Thanks for playing!");
            }
        }

        input.close();
    }
}