import java.util.Scanner;

public class Q12_Print1ToN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = input.nextInt();

        if (n > 0) {
            for (int i = 1; i <= n; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}
