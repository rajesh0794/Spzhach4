import java.util.Random;
import java.util.Scanner;
public class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        char choice;
        do {
            int randomNumber = r.nextInt(100) + 1;
            int count = 0;
            int max = 5;
            System.out.println("Number Guessing:");
            System.out.println("can u guess No Between the 1 - 100");
            System.out.println("You have " + max + " chances");
            while (count < max) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number between 1 and 100");
                    continue;
                }
                count++;
                if (guess == randomNumber) {
                    System.out.println("Correct!");
                    System.out.println("You guessed the number in " + count + " attempts.");
                    break;
                }
                if (Math.abs(guess - randomNumber) <= 5) {
                    System.out.println("Very close!");
                }
                if (guess < randomNumber) {
                    System.out.println("Too low");
                } else {
                    System.out.println("Too high");
                }
                System.out.println("Attempts left: " + (max - count));
            }
            if (count == max) {
                System.out.println("Game Over");
                System.out.println("The number was " + randomNumber);
            }
            System.out.print("Play again? (Y/N): ");
            choice = sc.next().charAt(0);
        } while (choice == 'Y' || choice == 'y');
        System.out.println("Thank you for playing.");
        sc.close();
    }
}