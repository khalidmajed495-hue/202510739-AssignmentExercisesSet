import java.util.Scanner;

public class Q25_MenuDoWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();

            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter first number: ");
                double first = input.nextDouble();
                System.out.print("Enter second number: ");
                double second = input.nextDouble();

                if (choice == 1) {
                    System.out.println("Result = " + (first + second));
                } else if (choice == 2) {
                    System.out.println("Result = " + (first - second));
                } else {
                    System.out.println("Result = " + (first * second));
                }
            } else if (choice != 4) {
                System.out.println("Invalid option.");
            }
        } while (choice != 4);

        System.out.println("Goodbye.");
        input.close();
    }
}
