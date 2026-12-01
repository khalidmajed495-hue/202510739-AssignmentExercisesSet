import java.util.Scanner;

public class Q23_PasswordChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = input.nextLine();

        while (!password.equals("Java123")) {
            System.out.print("Incorrect password. Try again: ");
            password = input.nextLine();
        }

        System.out.println("Correct password. Access granted.");
        input.close();
    }
}
