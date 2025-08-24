import java.util.*;
public class Main {

    public static void playGame(Scanner scanner) {
        Random random = new Random();
        int lower = 1;
        int upper = 100;
        int secretNumber = random.nextInt(upper - lower + 1) + lower;
        int maxAttempts = 7;
        int attempts = 0;
        boolean guessedCorrectly = false;

        System.out.println("\nI'm thinking of a number between " + lower + " and " + upper + ".");
        System.out.println("You have " + maxAttempts + " attempts to guess it correctly. Good luck!");

        
        while (attempts < maxAttempts) {
            System.out.print("\nAttempt " + (attempts + 1) + ": Enter your guess: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid whole number.");
                scanner.next(); 
                continue;
            }

            int guess = scanner.nextInt();
            attempts++;

            if (guess == secretNumber) {
                System.out.println("Great job! You guessed the number in " + attempts + " attempt(s).");
                guessedCorrectly = true;
                break;
            } else if (guess < secretNumber) {
                System.out.println("Too low. Try a higher number.");
            } else {
                System.out.println("Too high. Try a lower number.");
            }
        }

        if (!guessedCorrectly) {
            System.out.println("\nYou're out of attempts. The number was: " + secretNumber);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Number Guessing Game!");

        while (true) {
            playGame(scanner);

            System.out.print("\nWould you like to play again? (yes/no): ");
            String response = scanner.next().trim().toLowerCase();
            if (!response.equals("yes") && !response.equals("y")) {
                System.out.println("Thanks for playing! See you next time.");
                break;
            }
        }

        scanner.close();
    }
}
