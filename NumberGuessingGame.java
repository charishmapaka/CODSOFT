import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;
    private static final int MAX_ATTEMPTS = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int score = 0;

        displayWelcomeMessage();

        boolean playAgain = true;
        while (playAgain) {
            int targetNumber = generateRandomNumber(random);
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI'm thinking of a number between " + MIN_NUMBER + " and " + MAX_NUMBER + ".");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it!");

            while (attempts < MAX_ATTEMPTS && !guessedCorrectly) {
                int guess = getUserGuess(scanner);
                attempts++;

                if (guess == targetNumber) {
                    System.out.println("Congratulations! You guessed the number in " + attempts + " attempts.");
                    score++;
                    guessedCorrectly = true;
                } else if (guess < targetNumber) {
                    System.out.println("Try a bit higher. Attempts left: " + (MAX_ATTEMPTS - attempts));
                } else {
                    System.out.println("Try a bit lower. Attempts left: " + (MAX_ATTEMPTS - attempts));
                }
            }

            if (!guessedCorrectly) {
                System.out.println("You ran out of attempts. The correct number was: " + targetNumber);
            }

            playAgain = askToPlayAgain(scanner);
        }

        displayFinalScore(score);
        scanner.close();
    }

    private static void displayWelcomeMessage() {
        System.out.println("--- WELCOME TO THE NUMBER GUESSING GAME! ---");
        System.out.println("Can you guess the secret number?");
    }

    private static int generateRandomNumber(Random random) {
        return random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
    }

    private static int getUserGuess(Scanner scanner) {
        while (true) {
            System.out.print("Enter your guess: ");
            try {
                int guess = scanner.nextInt();
                if (guess >= MIN_NUMBER && guess <= MAX_NUMBER) {
                    return guess;
                } else {
                    System.out.println("Please enter a number between " + MIN_NUMBER + " and " + MAX_NUMBER + ".");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next(); // Clear the invalid input from the scanner
            }
        }
    }

    private static boolean askToPlayAgain(Scanner scanner) {
        System.out.print("Do you want to play again? (yes/no): ");
        String playChoice = scanner.next().trim().toLowerCase();
        return playChoice.equals("yes") || playChoice.equals("y");
    }

    private static void displayFinalScore(int score) {
        System.out.println("\n--- Game Over! ---");
        System.out.println("Your total score is: " + score + " rounds won.");
        System.out.println("Thanks for playing!");
    }
}