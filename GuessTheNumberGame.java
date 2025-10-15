import java.util.Random;
import java.util.Scanner;

public class GuessTheNumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int totalRounds = 3;
        int maxAttempts = 5;

        System.out.println("Welcome to the Guess the Number Game!");
        System.out.println("You have " + totalRounds + " rounds to play.");
        System.out.println("Try to guess the number between 1 and 100.");
        System.out.println("You get " + maxAttempts + " attempts per round. Let's begin!\n");

        for (int round = 1; round <= totalRounds; round++) {
            int targetNumber = random.nextInt(100) + 1;
            int attemptsLeft = maxAttempts;
            boolean guessedCorrectly = false;

            System.out.println("Round " + round + " starts now!");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                System.out.print("Attempt " + attempt + " - Enter your guess: ");
                int userGuess = scanner.nextInt();

                if (userGuess == targetNumber) {
                    System.out.println("Correct! You've guessed the number.");
                    guessedCorrectly = true;

                    // Scoring based on attempt
                    int roundScore = switch (attempt) {
                        case 1 -> 10;
                        case 2 -> 8;
                        case 3 -> 6;
                        case 4 -> 4;
                        case 5 -> 2;
                        default -> 0;
                    };

                    totalScore += roundScore;
                    System.out.println("You scored " + roundScore + " points this round.\n");
                    break;
                } else if (userGuess < targetNumber) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                attemptsLeft--;
                if (attemptsLeft > 0) {
                    System.out.println("You have " + attemptsLeft + " attempts left.\n");
                } else {
                    System.out.println("No attempts left! The correct number was: " + targetNumber + "\n");
                }
            }
        }

        System.out.println("Game Over!");
        System.out.println("Your final score: " + totalScore + " out of " + (totalRounds * 10));
        scanner.close();
    }
}
