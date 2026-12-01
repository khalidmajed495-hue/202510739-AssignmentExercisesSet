import java.util.Scanner;

public class Q27_NumberGuessing {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secretNumber = 7;
        int guess = 0;

        while (guess != secretNumber) {
            System.out.print("Guess the secret number (1 to 10): ");
            guess = input.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high. Try again.");
            } else if (guess < secretNumber) {
                System.out.println("Too low. Try again.");
            } else {
                System.out.println("Correct! You guessed it.");
            }
        }
        input.close();
    }
}
