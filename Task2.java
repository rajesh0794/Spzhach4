import java.util.Random;
import java.util.Scanner;
public class Task2 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Random random = new Random();
char ci;
do {
    int rn = random.nextInt(100) + 1;
    int c = 0;
    int mx = 5;
    System.out.println("Number can guess:");
    System.out.println("can u guess Numbers Between the 1 - 100");
    System.out.println("You have changes upto  " + mx + " ");
    while (c < mx) {
    System.out.print("Enter your guess number : ");
    int gs = sc.nextInt();
    if (gs < 1 || gs > 100) {
    System.out.println("Enter a number between 1 to 100");
    continue;
    }
    c++;
                if (gs == rn) {
                    System.out.println("Correct!");
                    System.out.println("You guessed the number in " + c + " attempts.");
                    break;
                }
                if (Math.abs(gs - rn) <= 5) {
                    System.out.println("Very close!");
                }
                if (gs < rn) {
                    System.out.println("too low need to increase That");
                } else {
                    System.out.println("too high need to decrease that ");
                }
                System.out.println("U Have Chances left" + (mx - c));
            }
            if (c == mx) {
                System.out.println("Game as Been over..");
                System.out.println("The number was " + rn);
            }
            System.out.print("Need to Play again.. (Y/N): ");
            ci = sc.next().charAt(0);
        } while (ci == 'Y' || ci == 'y');
        System.out.println("Thank you for playing.");
        sc.close();
    }
}