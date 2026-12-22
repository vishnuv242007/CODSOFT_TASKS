
import java.util.*;

class GuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        String play;

        do {
            int secretNumber = random.nextInt(100) + 1;
            int count = 5;
            boolean won = false;

            System.out.println("\nGuess the number between 1 and 100");

            while (count > 0) {
                System.out.print("Enter your number: ");
                int userGuess = input.nextInt();

                if (userGuess == secretNumber) {
                    System.out.println("Congratulations! Correct guess.");
                    totalScore++;
                    won = true;
                    break;
                }

                if (userGuess < secretNumber)
                    System.out.println("Your guess is too low.");
                else
                    System.out.println("Your guess is too high.");

                count--;
                System.out.println("Remaining attempts: " + count);
            }

            if (!won)
                System.out.println("You lost! The number was " + secretNumber);

            System.out.println("Current Score: " + totalScore);

            System.out.print("Do you want to play another round? (yes/no): ");
            play = input.next();

        } while (play.equalsIgnoreCase("yes"));

        System.out.println("\nFinal Score: " + totalScore);
        System.out.println("Thank you for playing!");

        input.close();
    }
}
